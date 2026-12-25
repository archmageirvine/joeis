package irvine.oeis.recur;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * The zero-shift Callaghan, Chew and Tanny meta-Fibonacci recurrence.
 * @author Gregory Morse
 */
public class CallaghanSequence extends EarlierTermRecurrence {

  private static long[] seeds(final int order, final boolean linear) {
    final long[] initial = new long[order];
    Arrays.fill(initial, 1);
    if (linear) {
      for (int k = 0; k < order; ++k) {
        initial[k] = k - 1;
      }
    }
    return initial;
  }

  /**
   * Construct the recurrence with constant initial values.
   * @param order number of summands
   */
  public CallaghanSequence(final int order) {
    this(order, false);
  }

  /**
   * Construct the recurrence.
   * @param order number of summands
   * @param linear whether to use the linear initial condition n - 2
   */
  public CallaghanSequence(final int order, final boolean linear) {
    super(1, seeds(order, linear), (n, earlier) -> {
      Z total = Z.ZERO;
      for (int k = 0; k < order; ++k) {
        final long t = n - k - earlier.apply(n - k - 1).longValueExact();
        total = total.add(t <= 0 ? Z.valueOf(linear ? t - 2 : 1) : earlier.apply(t));
      }
      return total;
    });
  }

  /**
   * Compute the lag R(n) for the constant-seed variant.
   * @param n positive index
   * @return the index of the delayed value
   */
  public Z lagIndex(final long n) {
    return n == 1 ? Z.ZERO : Z.valueOf(n).subtract(a(n - 1));
  }

  /**
   * Compute U(n) = T(R(n)) for the constant-seed variant.
   * @param n positive index
   * @return the delayed value
   */
  public Z lagValue(final long n) {
    final long index = lagIndex(n).longValueExact();
    return index <= 0 ? Z.ONE : a(index);
  }
}
