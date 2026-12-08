package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;

/**
 * Largest product of multiplicities of a partition and the number attaining it.
 * @author Gregory Morse
 */
public final class MaximumPartitionMultiplicityProduct {

  private static final class Line {
    private final Z mSlope;
    private final Z mBias;
    private final Z mCount;

    private Line(final Z slope, final int start, final Z count) {
      mSlope = slope;
      mBias = slope.multiply(start);
      mCount = count;
    }

    private Z value(final int k) {
      return mSlope.multiply(k).subtract(mBias);
    }
  }

  private Z[] mMaximum = {Z.ONE};
  private Z[] mCount = {Z.ONE};

  private static boolean dominated(final Line first, final Line middle, final Line last) {
    // Strict inequality: the middle line may attain a tied optimum at one point.
    return middle.mBias.subtract(first.mBias).multiply(last.mSlope.subtract(middle.mSlope))
      .compareTo(last.mBias.subtract(middle.mBias).multiply(middle.mSlope.subtract(first.mSlope))) > 0;
  }

  private static void add(final Deque<Line> hull, final Line candidate) {
    if (!hull.isEmpty() && hull.peekLast().mSlope.equals(candidate.mSlope)) {
      // A later line of the same (positive) slope has a lower intercept.
      return;
    }
    while (hull.size() >= 2) {
      final Line middle = hull.removeLast();
      if (!dominated(hull.peekLast(), middle, candidate)) {
        hull.addLast(middle);
        break;
      }
    }
    hull.addLast(candidate);
  }

  private void compute(final int limit) {
    Z[] values = new Z[limit + 1];
    Z[] counts = new Z[limit + 1];
    for (int n = 0; n <= limit; ++n) {
      values[n] = Z.valueOf(Math.max(1, n));
      counts[n] = Z.ONE;
    }
    // An optimum has consecutive part sizes and no singleton multiplicity
    // above size 1: gaps or singletons can be moved to part 1 to increase the product.
    for (int part = 2; (long) part * (part + 1L) <= limit; ++part) {
      final Z[] nextValues = values.clone();
      final Z[] nextCounts = counts.clone();
      for (int residue = 0; residue < part; ++residue) {
        final Deque<Line> hull = new ArrayDeque<>();
        int k = 2;
        for (int n = residue + 2 * part; n <= limit; n += part, ++k) {
          final int source = n - 2 * part;
          // On this residue class, a predecessor t yields (k - t) * values[t].
          // Values are nondecreasing since adding a part 1 never lowers the product.
          add(hull, new Line(values[source], k - 2, counts[source]));
          Z best = hull.peekFirst().value(k);
          Z ways = hull.peekFirst().mCount;
          while (hull.size() >= 2) {
            final Line first = hull.removeFirst();
            final Line second = hull.peekFirst();
            final Z value = second.value(k);
            final int cmp = value.compareTo(best);
            if (cmp < 0) {
              hull.addFirst(first);
              break;
            }
            ways = cmp == 0 ? ways.add(second.mCount) : second.mCount;
            best = value;
          }
          final int cmp = best.compareTo(values[n]);
          if (cmp > 0) {
            nextValues[n] = best;
            nextCounts[n] = ways;
          } else if (cmp == 0) {
            nextCounts[n] = counts[n].add(ways);
          }
        }
      }
      values = nextValues;
      counts = nextCounts;
    }
    mMaximum = values;
    mCount = counts;
  }

  private void ensure(final long n) {
    if (n >= mMaximum.length) {
      final int old = mMaximum.length;
      compute(Math.max(Math.toIntExact(n), Math.addExact(old, old / 2)));
    }
  }

  /**
   * Largest attainable product.
   * @param n partition size
   * @return the maximum
   */
  public Z maximum(final long n) {
    ensure(n);
    return mMaximum[Math.toIntExact(n)];
  }

  /**
   * Count the partitions attaining the maximum.
   * @param n partition size
   * @return the count
   */
  public Z count(final long n) {
    ensure(n);
    return mCount[Math.toIntExact(n)];
  }
}
