package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Maximum placements of nonattacking kings on planar strips of fixed even width.
 * @author Gregory Morse
 */
public class PlanarKingStripSequence extends Sequence1 {
  private final int mHalfWidth;
  private final int mMasks;
  private final int[][] mSources;
  private final Z[] mZeta;
  private Z[] mState;
  private Z[] mNext;
  private boolean mFirst = true;

  /**
   * Constructs the sequence for a 2h by 2n planar board.
   * @param h half the fixed width, from 1 to 12
   */
  public PlanarKingStripSequence(final int h) {
    if (h < 1 || h > 12) {
      throw new IllegalArgumentException("Expected half-width between 1 and 12");
    }
    mHalfWidth = h;
    mMasks = 1 << h;
    // Reflection sends the horizontal cut u to h-u and reverses the mask.
    final int length = (h / 2 + 1) * mMasks;
    mState = new Z[length];
    Arrays.fill(mState, Z.ONE);
    mNext = new Z[length];
    mZeta = new Z[length];
    mSources = new int[length][h + 1];
    for (int v = 0; v <= h / 2; ++v) {
      for (int s = 0; s < mMasks; ++s) {
        final int[] from = mSources[v * mMasks + s];
        for (int u = 0; u <= h; ++u) {
          final int allowed = allowedMask(u, v, s);
          from[u] = u <= h / 2 ? u * mMasks + allowed
            : (h - u) * mMasks + (Integer.reverse(allowed) >>> (Integer.SIZE - h));
        }
      }
    }
  }

  private static int interval(final int from, final int until) {
    return (1 << until) - (1 << from);
  }

  private static int allowedMask(final int u, final int v, final int s) {
    // A block row has one king in each 2x2 cell and a horizontal cut.
    // The upper vertical mask must be a subset of the lower mask.
    // Remove upper bits causing diagonal conflicts across the two cuts.
    if (v >= u + 2) {
      return s & ~(interval(u, v - 1) & ~(s >>> 1));
    }
    if (u >= v + 2) {
      return s & ~((interval(v, u - 1) & ~s) << 1);
    }
    return s;
  }

  private void advance() {
    System.arraycopy(mState, 0, mZeta, 0, mState.length);
    for (int base = 0; base < mZeta.length; base += mMasks) {
      // Subset zeta transform: each source lookup sums all permitted
      // upper masks for a fixed choice of the upper cut.
      for (int b = 1; b < mMasks; b <<= 1) {
        for (int start = base; start < base + mMasks; start += 2 * b) {
          for (int j = start; j < start + b; ++j) {
            mZeta[j + b] = mZeta[j + b].add(mZeta[j]);
          }
        }
      }
    }
    for (int i = 0; i < mSources.length; ++i) {
      Z value = Z.ZERO;
      for (final int j : mSources[i]) {
        value = value.add(mZeta[j]);
      }
      mNext[i] = value;
    }
    final Z[] tmp = mState;
    mState = mNext;
    mNext = tmp;
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
    } else {
      advance();
    }
    Z total = Z.ZERO;
    for (int u = 0; u <= mHalfWidth / 2; ++u) {
      Z sum = Z.ZERO;
      for (int s = u * mMasks; s < (u + 1) * mMasks; ++s) {
        sum = sum.add(mState[s]);
      }
      total = total.add(2 * u == mHalfWidth ? sum : sum.multiply2());
    }
    return total;
  }
}
