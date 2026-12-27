package irvine.oeis.a263;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A263448 Primes that can be expressed as a sum of primes where no digit appears more than once.
 * @author Georg Fischer, Gregory Morse
 */
public class A263448 extends FiniteSequence {

  private static int mask(final int n) {
    int mask = 0;
    for (int m = n; m > 0; m /= 10) {
      final int bit = 1 << (m % 10);
      if ((mask & bit) != 0) {
        return 0;
      }
      mask |= bit;
    }
    return mask;
  }

  private static boolean isSum(final int[] digits, final int n, final int start, final int used) {
    if (digits[n] != 0 && (digits[n] & used) == 0) {
      return true;
    }
    if (Integer.bitCount(used) + Functions.DIGIT_LENGTH.i(n) <= 10) {
      for (int p = start; p <= n / 2; ++p) {
        if (digits[p] != 0 && (digits[p] & used) == 0 && isSum(digits, n - p, p + 1, used | digits[p])) {
          return true;
        }
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A263448() {
    super(1, FINITE, new Z[0]);
    // A d-digit sum needs at least d digits among the summands, so d <= 5.
    final Fast prime = new Fast();
    final int[] digits = new int[100000];
    for (int p = 2; p < digits.length; p = (int) prime.nextPrime(p)) {
      digits[p] = mask(p);
      if (digits[p] != 0 && isSum(digits, p, 2, digits[p])) {
        add(Z.valueOf(p));
      }
    }
  }
}
