package irvine.oeis.a331;

import irvine.factor.prime.Fast;
import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A331020 Values k for successive maximal records of the function A defined as A(prime(k)) = log(prime(k)) - prime(k)/Pi(prime(k)) where Pi(prime(k)) is number of primes &lt;= prime(k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A331020 extends FiniteSequence {

  /** Construct the sequence. */
  public A331020() {
    super(1, FINITE, new int[0]);
    final Fast prime = new Fast();
    CR best = CR.valueOf(-2);
    long p = 1;
    // The global maximum of log(x) - x/pi(x) occurs at the 2688th prime.
    for (int k = 1; k <= 2688; ++k) {
      p = prime.nextPrime(p);
      final CR value = CR.valueOf(p).log().subtract(CR.valueOf(p).divide(k));
      if (value.compareTo(best) > 0) {
        best = value;
        add(Z.valueOf(k));
      }
    }
  }
}
