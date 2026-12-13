package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts binary rectangles whose adjacent blocks have distinct clockwise rise counts.
 * @author Gregory Morse
 */
public class BinaryNeighborBlockArray extends UpperLeftTriangle {

  private static final long EVEN = 0x5555555555555555L;
  private static final long[][] CHOOSE = {{1}, {1, 1}, {1, 2, 1}, {1, 3, 3, 1}};
  private final ClockwiseBlockArray mGeneral = new ClockwiseBlockArray(2, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT);
  private final Map<Integer, Width> mWidths = new HashMap<>();

  /** Construct the array of rectangle counts read by antidiagonals. */
  public BinaryNeighborBlockArray() {
    super(1, 1, 1, -1);
    hasRAM(true);
  }

  private static long weight(final int edges, final int required) {
    return required < 0 || required > edges ? 0 : CHOOSE[edges][required];
  }

  private static void add(final PackedProfileCounts next, final long key, final long count, final Z large,
                          final long multiplier) {
    if (count > 0 && count <= Long.MAX_VALUE / multiplier) {
      next.add(key, count * multiplier, null);
    } else {
      next.add(key, -1, (count > 0 ? Z.valueOf(count) : large).multiply(multiplier));
    }
  }

  private static final class Strip {
    private final long mColumns;
    private final long mEnds;
    private final int mParity;
    private PackedProfileCounts mCounts = new PackedProfileCounts();

    private Strip(final int width, final int parity) {
      mColumns = (1L << width) - 1;
      mEnds = 1 | (1L << (width - 1));
      mParity = parity;
      final long first = special(0);
      // Flipping one vertex checkerboard interchanges the 0 and 4 edge-change
      // blocks. Fix the bit of the first such block to break this symmetry.
      final long free = first ^ Long.lowestOneBit(first);
      for (long s = free; ; s = (s - 1) & free) {
        mCounts.add(s, 1, null);
        if (s == 0) {
          break;
        }
      }
    }

    private long special(final int row) {
      return (row & 1) == mParity ? mColumns & EVEN : mColumns & ~EVEN;
    }

    private void extend(final PackedProfileCounts next, final long key, final long unknown,
                        final long odd, final long high, final int slot,
                        final long ways, final int top) {
      if (unknown == 0) {
        final long count = mCounts.count(slot);
        add(next, key, count, count < 0 ? mCounts.large(mCounts.key(slot)) : null, ways);
      } else {
        final long bit = Long.lowestOneBit(unknown);
        final long remaining = unknown ^ bit;
        final int exterior = top + ((bit & mEnds) == 0 ? 0 : 1);
        final int known = ((bit & odd) == 0 ? 0 : 1) + ((bit & high) == 0 ? 0 : 2);
        final long without = weight(exterior, 2 - known);
        if (without > 0) {
          extend(next, key, remaining, odd, high, slot, ways * without, top);
        }
        final long with = weight(exterior, 1 - known);
        if (with > 0) {
          extend(next, key | bit, remaining, odd, high, slot, ways * with, top);
        }
      }
    }

    private void advance(final int row) {
      final long split = special(row);
      final long ordinary = mColumns ^ split;
      final long boundary = row == 0 ? ordinary : ordinary & mEnds;
      final long interior = ordinary ^ boundary;
      final PackedProfileCounts next = new PackedProfileCounts();
      for (int p = 0; p < mCounts.capacity(); ++p) {
        final long count = mCounts.count(p);
        if (count != 0) {
          final long key = mCounts.key(p);
          final long a = key & ordinary;
          final long current = key & split;
          final long b = current << 1;
          final long c = current >>> 1;
          final long odd = a ^ b ^ c;
          final long high = (a & b) | (a & c) | (b & c);
          // Where there is no exterior edge, the newly assigned bit is
          // forced to 1 if the three known edges sum to 1, and to 0 if 2.
          if ((interior & ~(odd ^ high)) == 0) {
            final long forced = interior & odd;
            extend(next, current | forced, boundary, odd, high, p, 1, row == 0 ? 1 : 0);
          }
        }
      }
      mCounts = next;
    }

    private Z finish(final int row) {
      final long split = special(row);
      final long ordinary = mColumns ^ split;
      final long interior = ordinary & ~mEnds;
      final long boundary = ordinary & mEnds;
      final int exterior = row == 0 ? 2 : 1;
      long sum = 0;
      Z big = Z.ZERO;
      for (int p = 0; p < mCounts.capacity(); ++p) {
        final long count = mCounts.count(p);
        if (count != 0) {
          final long key = mCounts.key(p);
          final long a = key & ordinary;
          final long current = key & split;
          final long b = current << 1;
          final long c = current >>> 1;
          final long odd = a ^ b ^ c;
          final long high = (a & b) | (a & c) | (b & c);
          long ways;
          if (row > 0) {
            ways = (interior & ~(odd ^ high)) == 0 ? 1 : 0;
          } else if ((interior & odd & high) == 0) {
            ways = 1L << Long.bitCount(interior & odd);
          } else {
            ways = 0;
          }
          for (long ends = boundary; ways != 0 && ends != 0; ends &= ends - 1) {
            final long bit = Long.lowestOneBit(ends);
            final int known = ((odd & bit) == 0 ? 0 : 1) + ((high & bit) == 0 ? 0 : 2);
            ways *= weight(exterior + 1, 2 - known);
          }
          if (ways != 0) {
            if (count > 0 && count <= (Long.MAX_VALUE - sum) / ways) {
              sum += count * ways;
            } else {
              big = big.add((count > 0 ? Z.valueOf(count) : mCounts.large(key)).multiply(ways));
            }
          }
        }
      }
      return big.add(sum);
    }
  }

  private static final class Width {
    private final Strip mFirst;
    private final Strip mSecond;
    private final List<Z> mTotals = new ArrayList<>();

    private Width(final int width) {
      mFirst = new Strip(width, 0);
      // Reflecting across a vertical line swaps the two checkerboards
      // when the width is even; the block score is reflection-invariant.
      mSecond = (width & 1) == 0 ? null : new Strip(width, 1);
    }

    private Z count(final int height) {
      while (mTotals.size() < height) {
        final int row = mTotals.size();
        if (row > 0) {
          mFirst.advance(row - 1);
          if (mSecond != null) {
            mSecond.advance(row - 1);
          }
        }
        final Z first = mFirst.finish(row);
        final Z both = mSecond == null ? first.multiply2() : first.add(mSecond.finish(row));
        // Undo the fixed first bit and choose either value of one vertex;
        // the edge changes then determine every other vertex uniquely.
        mTotals.add(both.shiftLeft(2));
      }
      return mTotals.get(height - 1);
    }
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    final int width = Math.min(i, j);
    if (width <= 1 || width >= Long.SIZE - 1) {
      return mGeneral.matrixElement(i, j);
    }
    return mWidths.computeIfAbsent(width, Width::new).count(Math.max(i, j));
  }
}
