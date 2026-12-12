package irvine.oeis.a228;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A228058 Odd numbers of the form p^(1+4k) * r^2, where p is prime of the form 1+4m, r &gt; 1, and gcd(p,r) = 1. (Euler's criteria for odd perfect numbers).
 * @author Gregory Morse
 */
public class A228058 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A228058() {
    super(1, 1, 4, A228058::is);
  }

  private static boolean is(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    if (primes.length < 2) {
      return false;
    }
    boolean special = false;
    for (final Z p : primes) {
      final int exponent = fs.getExponent(p);
      if ((exponent & 1) != 0) {
        if (special || (exponent & 3) != 1 || p.mod(4) != 1) {
          return false;
        }
        special = true;
      }
    }
    return special;
  }
}
