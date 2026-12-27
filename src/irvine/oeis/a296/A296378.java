package irvine.oeis.a296;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A296378 Fibonacci numbers that can be expressed as a sum of two or more Fibonacci numbers such that no digit appears more than once in the equation.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A296378 extends FiniteSequence {

  private static int mask(final int n) {
    final int mask = Functions.SYNDROME.i(n);
    return Integer.bitCount(mask) == Functions.DIGIT_LENGTH.i(n) ? mask : 0;
  }

  private static boolean isSum(final int remaining, final int limit, final int used) {
    for (int k = limit; k >= 2; --k) {
      final int f = Functions.FIBONACCI.i(k);
      if (f <= remaining) {
        final int mask = mask(f);
        if (mask != 0 && (used & mask) == 0 && (f == remaining || isSum(remaining - f, k - 1, used | mask))) {
          return true;
        }
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A296378() {
    super(1, FINITE, new Z[0]);
    // The total number of digits of the summands is at least that of their sum.
    for (int n = 3; ; ++n) {
      final int f = Functions.FIBONACCI.i(n);
      if (f >= 100000) {
        break;
      }
      final int mask = mask(f);
      if (mask != 0 && isSum(f, n - 1, mask)) {
        add(Z.valueOf(f));
      }
    }
  }
}
