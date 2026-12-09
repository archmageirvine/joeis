package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntFunction;

import irvine.math.z.Z;

/**
 * Counts bounded-displacement strip permutations with a ragged, early-expiry frontier.
 * @author Gregory Morse
 */
public class GridIntervalDisplacementPermutation extends AbstractSequence {

  private final IntFunction<Z> mCounts;
  private int mLength;

  /**
   * Count permutations of successive rectangles with a fixed breadth.
   * @param offset sequence offset
   * @param breadth fixed dimension
   * @param length initial varying dimension
   * @param transpose whether the fixed dimension is the number of columns
   * @param shear slope of the sweep order
   * @param moves allowed (row, column) displacements
   */
  protected GridIntervalDisplacementPermutation(final int offset, final int breadth, final int length,
                                                final boolean transpose, final int shear, final int[]... moves) {
    super(offset);
    final int[][] oriented;
    if (transpose) {
      oriented = new int[moves.length][];
      for (int k = 0; k < moves.length; ++k) {
        oriented[k] = new int[] {moves[k][1], moves[k][0]};
      }
    } else {
      oriented = moves;
    }
    final Front front = new Front(breadth, shear, oriented);
    if (front.mSpan <= Long.SIZE) {
      mCounts = front::count;
    } else {
      final SkewGridMatchingSweep fallback = new SkewGridMatchingSweep(breadth, shear, oriented);
      mCounts = fallback::count;
    }
    mLength = length;
  }

  @Override
  public Z next() {
    return mCounts.apply(mLength++);
  }

  private static final class Front {
    private final int mBreadth;
    private final int[] mStart;
    private final int mMaxStart;
    private final int mLeft;
    private final long mSpan;
    private final boolean mFeasible;
    private final int[][] mChoices;
    private final int[][] mExpires;
    private Map<Long, Z> mPrefix = Map.of(0L, Z.ONE);
    private int mProcessed = 0;

    private Front(final int breadth, final int shear, final int[][] moves) {
      mBreadth = breadth;
      mStart = new int[breadth];
      mMaxStart = Math.multiplyExact(Math.abs(shear), breadth - 1);
      final int minimum = Math.min(0, Math.multiplyExact(shear, breadth - 1));
      final int[] earliestOffset = new int[breadth];
      Arrays.fill(earliestOffset, Integer.MAX_VALUE);
      int low = 0;
      int high = 0;
      mChoices = new int[breadth][];
      for (int r = 0; r < breadth; ++r) {
        mStart[r] = Math.subtractExact(Math.multiplyExact(shear, r), minimum);
        final List<Integer> possible = new ArrayList<>();
        for (final int[] move : moves) {
          final int dr = move[0];
          if (dr >= -r && dr < breadth - r) {
            final int dc = Math.addExact(move[1], Math.multiplyExact(shear, dr));
            final int offset = Math.addExact(dr, Math.multiplyExact(breadth, dc));
            possible.add(offset);
            low = Math.min(low, offset);
            high = Math.max(high, offset);
            earliestOffset[r + dr] = Math.min(earliestOffset[r + dr], offset);
          }
        }
        mChoices[r] = possible.stream().distinct().mapToInt(Integer::intValue).toArray();
      }
      mLeft = Math.negateExact(low);
      mSpan = (long) high - low + 1;
      final List<List<Integer>> expire = new ArrayList<>();
      for (int r = 0; r < breadth; ++r) {
        expire.add(new ArrayList<>());
      }
      boolean feasible = true;
      for (int r = 0; r < breadth; ++r) {
        final int offset = earliestOffset[r];
        // This also guarantees that targets beyond length expire at or after the prefix cut.
        if (offset == Integer.MAX_VALUE || (long) mStart[r] * breadth + r < offset) {
          feasible = false; // The first target of this row can have no reachable predecessor.
        } else {
          final int sourcePhase = Math.toIntExact(Math.floorMod((long) r - offset, breadth));
          expire.get(sourcePhase).add(offset);
        }
      }
      mFeasible = feasible;
      mExpires = new int[breadth][];
      for (int r = 0; r < breadth; ++r) {
        mExpires[r] = expire.get(r).stream().mapToInt(Integer::intValue).toArray();
      }
    }

    private boolean inside(final int p, final int length) {
      final int column = Math.floorDiv(p, mBreadth) - mStart[Math.floorMod(p, mBreadth)];
      return column >= 0 && (length < 0 || column < length);
    }

    private Map<Long, Z> advance(final Map<Long, Z> states, final int p, final int length) {
      final boolean source = inside(p, length);
      long allowed = 0;
      if (source) {
        for (final int d : mChoices[p % mBreadth]) {
          if (inside(Math.addExact(p, d), length)) {
            allowed |= 1L << (d + mLeft);
          }
        }
      }
      long insideExpires = 0;
      long outsideExpires = 0;
      for (final int d : mExpires[p % mBreadth]) {
        if (inside(Math.addExact(p, d), length)) {
          insideExpires |= 1L << (d + mLeft);
        } else {
          outsideExpires |= 1L << (d + mLeft);
        }
      }
      final long expires = insideExpires | outsideExpires;
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> e : states.entrySet()) {
        final long used = e.getKey();
        if ((used & outsideExpires) != 0) {
          continue;
        }
        final long missing = insideExpires & ~used;
        if ((missing & (missing - 1)) != 0) {
          continue;
        }
        final long remain = (used & ~expires) >>> 1;
        if (missing != 0) {
          if ((allowed & missing) != 0) {
            next.merge(remain, e.getValue(), Z::add);
          }
        } else if (!source) {
          next.merge(remain, e.getValue(), Z::add);
        } else {
          for (long free = allowed & ~used; free != 0; free &= free - 1) {
            next.merge(remain | (Long.lowestOneBit(free) >>> 1), e.getValue(), Z::add);
          }
        }
      }
      return next;
    }

    private Z count(final int length) {
      if (length == 0) {
        return Z.ONE;
      }
      if (!mFeasible) {
        return Z.ZERO;
      }
      final int cut = Math.multiplyExact(length, mBreadth);
      if (cut < mProcessed) {
        throw new IllegalArgumentException("The strip lengths must not decrease");
      }
      for (; mProcessed < cut && !mPrefix.isEmpty(); ++mProcessed) {
        mPrefix = advance(mPrefix, mProcessed, -1);
      }
      Map<Long, Z> finite = mPrefix;
      final int stop = Math.addExact(Math.multiplyExact(Math.addExact(length, mMaxStart), mBreadth), mLeft);
      for (int p = cut; p < stop && !finite.isEmpty(); ++p) {
        finite = advance(finite, p, length);
      }
      return finite.getOrDefault(0L, Z.ZERO);
    }
  }
}
