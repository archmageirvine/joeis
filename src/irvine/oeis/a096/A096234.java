package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A096234 Base 10 "digit addition generators": a(n) = smallest m such that m + (sum of digits of m) = n, or -1 if no such m exists.
 * @author Gregory Morse
 */
public class A096234 extends Sequence0 {

  private long mN = -1;

  /**
   * Return the least decimal generator of n.
   * @param n nonnegative target
   * @return the least generator, or -1 if there is none
   */
  public static long generator(final long n) {
    // The digit sum is at most 9 times the number of digits.
    for (long k = Math.max(0, n - 9 * Functions.DIGIT_LENGTH.l(n)); k < n; ++k) {
      if (Functions.DIGIT_SUM.l(k) == n - k) {
        return k;
      }
    }
    return n == 0 ? 0 : -1;
  }

  @Override
  public Z next() {
    return Z.valueOf(generator(++mN));
  }
}
