package irvine.oeis;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;

/**
 * Balanced diagonal strips with upper-left label zero, counted by joining the histograms of the checkerboard components.
 * @author Gregory Morse
 */
public final class BalancedDiagonalStrips {

  private static final class Step {
    private final int mColumn;
    private final int mShift;

    private Step(final int column, final int shift) {
      mColumn = column;
      mShift = shift;
    }
  }

  private final int mK;
  private final int mAll;
  private final int[] mAbove;
  private final int[] mBelow;
  private final int[][][] mColumns = new int[2][][];
  private final List<List<List<Step>>> mMoves = new ArrayList<>();
  private final boolean mVerticalReflection;
  private final boolean mHorizontalReflection;
  private final Rule mRule;
  private final Direction mFirst;
  private final Direction[] mOther;

  /**
   * Construct a counter with the given diagonal restrictions.
   * @param k strip height and alphabet size, at least two
   * @param rule modular rule
   * @param first a diagonal neighbor
   * @param other any further diagonal neighbors
   */
  public BalancedDiagonalStrips(final int k, final Rule rule, final Direction first, final Direction... other) {
    if (k < 2 || k >= Integer.SIZE - 1) {
      throw new IllegalArgumentException("Invalid strip height");
    }
    final EnumSet<Direction> directions = EnumSet.of(first, other);
    final boolean nw = directions.remove(Direction.NORTHWEST);
    final boolean ne = directions.remove(Direction.NORTHEAST);
    final boolean sw = directions.remove(Direction.SOUTHWEST);
    final boolean se = directions.remove(Direction.SOUTHEAST);
    if (!directions.isEmpty()) {
      throw new IllegalArgumentException("Expected diagonal neighbors");
    }
    mK = k;
    mRule = rule;
    mFirst = first;
    mOther = other.clone();
    mAll = (1 << k) - 1;
    mVerticalReflection = nw == sw && ne == se;
    mHorizontalReflection = nw == ne && sw == se;
    mAbove = new int[k];
    mBelow = new int[k];
    for (int a = 0; a < k; ++a) {
      final int up = 1 << ((a + 1) % k);
      final int down = 1 << ((a + k - 1) % k);
      final int forward = rule == Rule.SAME_OR_NEXT ? (1 << a) | up : mAll ^ up;
      final int reverse = rule == Rule.SAME_OR_NEXT ? (1 << a) | down : mAll ^ down;
      mAbove[a] = (nw ? forward : mAll) & (se ? reverse : mAll);
      mBelow[a] = (sw ? forward : mAll) & (ne ? reverse : mAll);
    }
  }

  private void prepare() {
    if (!mMoves.isEmpty()) {
      return;
    }
    for (int parity = 0; parity < 2; ++parity) {
      final int height = (mK + 1 - parity) / 2;
      int types = 1;
      for (int i = 1; i < height; ++i) {
        types = Math.multiplyExact(types, mK);
      }
      mColumns[parity] = new int[types][height];
      for (int type = 0; type < types; ++type) {
        int t = type;
        for (int i = height - 1; i > 0; --i) {
          mColumns[parity][type][i] = t % mK;
          t /= mK;
        }
      }
    }
    for (int parity = 0; parity < 2; ++parity) {
      final List<List<Step>> table = new ArrayList<>();
      for (final int[] old : mColumns[1 - parity]) {
        final int[] choices = new int[mColumns[parity][0].length];
        for (int i = 0; i < choices.length; ++i) {
          final int row = parity + 2 * i;
          final int above = row == 0 ? mAll : mAbove[old[(row - 1) / 2]];
          final int below = row + 1 == mK ? mAll : mBelow[old[(row + 1) / 2]];
          choices[i] = above & below;
        }
        final List<Step> moves = new ArrayList<>();
        for (int labels = choices[0]; labels != 0; labels &= labels - 1) {
          moves(choices, 1, 0, Integer.numberOfTrailingZeros(labels), moves);
        }
        table.add(moves);
      }
      mMoves.add(table);
    }
  }

  private void moves(final int[] choices, final int row, final int type, final int shift, final List<Step> moves) {
    if (row == choices.length) {
      moves.add(new Step(type, shift));
    } else {
      for (int labels = choices[row]; labels != 0; labels &= labels - 1) {
        final int label = Integer.numberOfTrailingZeros(labels);
        moves(choices, row + 1, type * mK + (label + mK - shift) % mK, shift, moves);
      }
    }
  }

  private long rotate(final long counts, final int shift, final int bits) {
    final int lower = shift * bits;
    return (counts >>> lower) | ((counts & ((1L << lower) - 1)) << ((mK - shift) * bits));
  }

  private PackedStripLayer component(final int start, final int length, final int bits, final long limit, final long guard,
                                     final long[][] profiles) {
    final int width = mK * bits;
    final long mask = (1L << width) - 1;
    PackedStripLayer old = new PackedStripLayer();
    PackedStripLayer next = new PackedStripLayer();
    for (int type = 0; type < profiles[start].length; ++type) {
      if (((limit - profiles[start][type]) & guard) == guard) {
        old.add(((long) type << width) | profiles[start][type], Z.ONE);
      }
    }
    final long[] rotated = new long[mK];
    for (int col = 1; col < length; ++col) {
      final int parity = (start + col) & 1;
      final List<List<Step>> table = mMoves.get(parity);
      final long[] profile = profiles[parity];
      next.clear();
      for (int i = 0; i < old.capacity(); ++i) {
        final long key = old.key(i);
        if (key != 0) {
          final long used = key & mask;
          for (int s = 0; s < mK; ++s) {
            rotated[s] = rotate(used, s, bits);
          }
          for (final Step step : table.get((int) (key >>> width))) {
            final long total = rotated[step.mShift] + profile[step.mColumn];
            if (((limit - total) & guard) == guard) {
              next.add(((long) step.mColumn << width) | total, old.value(i));
            }
          }
        }
      }
      final PackedStripLayer swap = old;
      old = next;
      next = swap;
    }
    next.clear();
    for (int i = 0; i < old.capacity(); ++i) {
      if (old.key(i) != 0) {
        next.add(old.key(i) & mask, old.value(i));
      }
    }
    return next;
  }

  /**
   * Count strips of the given length.
   * @param n number of copies of each label
   * @return the number of strips
   */
  public Z count(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    final int length = Math.toIntExact(n);
    final int bits = Integer.SIZE + 1 - Integer.numberOfLeadingZeros(Math.max(length, mK));
    // Both the packed counts and a normalized component column must fit in the key.
    final int columnBits = (mK - 1) / 2 * (Integer.SIZE - Integer.numberOfLeadingZeros(mK - 1));
    if (mK * bits + columnBits >= Long.SIZE) {
      return new BalancedDirectionalStrips(mK, mRule, mFirst, mOther).count(n);
    }
    if (length == 1) {
      return Functions.FACTORIAL.z(mK - 1);
    }
    prepare();
    final long[][] profiles = new long[2][];
    for (int p = 0; p < 2; ++p) {
      profiles[p] = new long[mColumns[p].length];
      for (int t = 0; t < profiles[p].length; ++t) {
        for (final int a : mColumns[p][t]) {
          profiles[p][t] += 1L << (a * bits);
        }
      }
    }
    long guard = 0;
    long uniform = 0;
    for (int a = 0; a < mK; ++a) {
      guard |= 1L << (a * bits + bits - 1);
      uniform |= n << (a * bits);
    }
    final PackedStripLayer left = component(0, length, bits, uniform | guard, guard, profiles);
    // A component-exchanging reflection preserves its rotation-summed histogram.
    final boolean symmetric = (mK & 1) == 0 && mVerticalReflection || (length & 1) == 0 && mHorizontalReflection;
    final PackedStripLayer right = symmetric ? left : component(1, length, bits, uniform | guard, guard, profiles);
    Z total = Z.ZERO;
    for (int i = 0; i < left.capacity(); ++i) {
      if (left.key(i) != 0) {
        final long complement = uniform - left.key(i);
        // The upper-left label is fixed; only the second component's anchor can shift.
        for (int s = 0; s < mK; ++s) {
          final Z count = right.get(rotate(complement, s, bits));
          if (count != null) {
            total = total.add(left.value(i).multiply(count));
          }
        }
      }
    }
    return total;
  }
}
