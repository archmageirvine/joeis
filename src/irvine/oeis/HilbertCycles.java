package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a163.A163355;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * Cycle statistics of the Hilbert permutation A163355.
 * @author Gregory Morse
 */
public final class HilbertCycles {

  private HilbertCycles() {
  }

  /**
   * Return the length of the permutation orbit.
   */
  public static long length(final long n) {
    if (n >= 1L << 62) {
      final A163355 permutation = new A163355();
      final Z first = Z.valueOf(n);
      Z v = first;
      long length = 0;
      do {
        v = permutation.a(v);
        ++length;
      } while (!v.equals(first));
      return length;
    }
    long length = 0;
    long v = n;
    do {
      v = A163355.hilbertIndex(v);
      ++length;
    } while (v != n);
    return length;
  }

  /**
   * Test whether the permutation orbit has the requested length.
   */
  public static boolean hasLength(final long n, final long length) {
    if (n >= 1L << 62) {
      return length(n) == length;
    }
    long v = n;
    for (long step = 1; step <= length; ++step) {
      v = A163355.hilbertIndex(v);
      if (v == n) {
        return step == length;
      }
    }
    return false;
  }

  /**
   * Mark the points in the orbit and return its length.
   */
  public static long markOrbit(final long first, final long lo, final LongDynamicBooleanArray visited) {
    long v = first;
    long length = 0;
    do {
      visited.set(v - lo);
      ++length;
      v = A163355.hilbertIndex(v);
    } while (v != first);
    return length;
  }

  /**
   * Cycle statistics for one base-four length.
   */
  public static final class Forest {

    private final long mCount;
    private final long mMaximum;
    private final Z mOrder;

    private Forest(final long count, final long maximum, final Z order) {
      mCount = count;
      mMaximum = maximum;
      mOrder = order;
    }

    /**
     * Return the exact count.
     */
    public long count() {
      return mCount;
    }

    /**
     * Return the largest orbit size.
     */
    public long maximum() {
      return mMaximum;
    }

    /**
     * Return the order of the permutation.
     */
    public Z order() {
      return mOrder;
    }
  }

  /**
   * Return the cycle statistics for this base-four length.
   */
  public static Forest forest(final int digits) {
    if (digits == 0) {
      return new Forest(1, 1, Z.ONE);
    }
    final Z start = Z.ONE.shiftLeft(2 * (digits - 1));
    final long lo = start.longValueExact();
    final long size = start.shiftLeft(2).longValueExact() - lo;
    final LongDynamicBooleanArray visited = new LongDynamicBooleanArray();
    long count = 0;
    long maximum = 0;
    Z order = Z.ONE;
    for (long k = visited.nextClearBit(-1); k < size; k = visited.nextClearBit(k)) {
      final long length = markOrbit(lo + k, lo, visited);
      ++count;
      maximum = Math.max(maximum, length);
      order = order.lcm(Z.valueOf(length));
    }
    return new Forest(count, maximum, order);
  }

  private static Z fixedPoints(final int digits, final int power) {
    // Each application of the permutation needs two suffix bits. Read a
    // digit through all applications and retain paths on which it is fixed.
    final int size = 1 << (2 * power);
    Z[] counts = new Z[size];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int pos = digits - 1; pos >= 0; --pos) {
      final int parity = pos & 1;
      final Z[] next = new Z[size];
      Arrays.fill(next, Z.ZERO);
      for (int states = 0; states < size; ++states) {
        if (!counts[states].isZero()) {
          for (int d = pos == digits - 1 ? 1 : 0; d < 4; ++d) {
            int v = d;
            int dest = states;
            for (int bit = 0; bit < 2 * power; bit += 2) {
              final int s = A163355.inputDigit((states >>> bit) & 3, v);
              v = A163355.outputDigit(parity, s);
              dest ^= A163355.suffixTransform(parity, s) << bit;
            }
            if (v == d) {
              next[dest] = next[dest].add(counts[states]);
            }
          }
        }
      }
      counts = next;
    }
    Z total = Z.ZERO;
    for (final Z count : counts) {
      total = total.add(count);
    }
    return total;
  }

  /**
   * Count the three-cycles of this base-four length.
   */
  public static Z threes(final int digits) {
    return fixedPoints(digits, 3).subtract(fixedPoints(digits, 1)).divide(3);
  }
}
