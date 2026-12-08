package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/** Counts low-energy partial boards by their open equal-neighbor demands. */
final class EqualNeighborEnergyFrontier {
  private final int mSide;
  private final int mEnergy;
  private final int[] mSquare;
  private final int mBits;
  private final int mMask;
  private final int mCostBits;
  private final int mCostMask;

  EqualNeighborEnergyFrontier(final int side, final int energy) {
    this(side, energy, false);
  }

  EqualNeighborEnergyFrontier(final int side, final int energy, final boolean binary) {
    mSide = side;
    mEnergy = energy;
    // Every positive value must occur with an equal neighbor.
    mSquare = new int[1 + (binary ? 1 : Functions.SQRT.i(energy / 2))];
    for (int k = 1; k < mSquare.length; ++k) {
      mSquare[k] = k * k;
    }
    mBits = Integer.SIZE - Integer.numberOfLeadingZeros(2 * mSquare.length - 1);
    mMask = (1 << mBits) - 1;
    mCostBits = Integer.SIZE - Integer.numberOfLeadingZeros(energy);
    mCostMask = (1 << mCostBits) - 1;
  }

  boolean fits() {
    return (long) mSide * mBits + mCostBits <= Long.SIZE;
  }

  private PackedProfileCounts cell(final PackedProfileCounts prior, final int row, final int col) {
    final int shift = col * mBits + mCostBits;
    final int leftShift = shift - mBits;
    final long clear = ~((long) mMask << shift | mCostMask);
    final boolean rightEdge = col + 1 == mSide;
    final boolean bottom = row + 1 == mSide;
    final PackedProfileCounts next = new PackedProfileCounts();
    for (int p = 0; p < prior.capacity(); ++p) {
      final long count = prior.count(p);
      if (count != 0) {
        final long key = prior.key(p);
        final int above = (int) (key >>> shift) & mMask;
        final int left = col == 0 ? 0 : (int) (key >>> leftShift) & mMask;
        final int upper = above >>> 1;
        final int oldCost = (int) key & mCostMask;
        final boolean forced = row > 0 && (above & 1) != 0;
        final int min = forced ? upper : 0;
        final int max = forced ? upper : mSquare.length - 1;
        final Z large = count < 0 ? prior.large(key) : null;
        for (int x = min; x <= max; ++x) {
          final boolean sameLeft = col > 0 && x == left >>> 1;
          final boolean sameAbove = row > 0 && x == upper;
          final boolean open = !sameLeft && !sameAbove;
          final boolean leftOpen = (left & 1) != 0 && !sameLeft;
          if (!bottom || !leftOpen && !(rightEdge && open)) {
            // The key includes energy already paid and positive energy forced
            // by each finalized open demand. The current rightmost bit is
            // pending until we can test its right neighbor.
            final int cost = oldCost + (forced ? 0 : mSquare[x])
              + (leftOpen ? mSquare[left >>> 1] : 0) + (rightEdge && open ? mSquare[x] : 0);
            if (cost <= mEnergy) {
              long to = (key & clear) | cost | ((long) (2 * x + (open ? 1 : 0)) << shift);
              if (sameLeft) {
                to &= ~(1L << leftShift);
              }
              next.add(to, count, large);
            }
          }
        }
      }
    }
    return next;
  }

  Z count() {
    PackedProfileCounts layer = new PackedProfileCounts();
    layer.add(0, 1, null);
    for (int r = 0; r < mSide; ++r) {
      for (int c = 0; c < mSide; ++c) {
        layer = cell(layer, r, c);
      }
    }
    Z total = Z.ZERO;
    for (int p = 0; p < layer.capacity(); ++p) {
      final long count = layer.count(p);
      if (count != 0 && (layer.key(p) & mCostMask) == mEnergy) {
        total = total.add(count < 0 ? layer.large(layer.key(p)) : Z.valueOf(count));
      }
    }
    return total;
  }
}
