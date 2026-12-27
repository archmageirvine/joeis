package irvine.oeis.a087;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A087312 a(1) = 1; for n &gt; 1, a(n) is the smallest number == -1 (mod a(n-1)), greater than n, with the same prime signature as n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A087312 extends FiniteSequence {

  /** Construct the sequence. */
  public A087312() {
    super(1, FINITE, new Z[] {Z.ONE});
    final Fast prime = new Fast();
    long t = 1;
    // Through 7, omega and bigomega uniquely fix the signature.
    for (int n = 2; n <= 7; ++n) {
      long k = t - 1;
      while (k <= n || Functions.OMEGA.i(k) != Functions.OMEGA.i(n) || Functions.BIG_OMEGA.i(k) != Functions.BIG_OMEGA.i(n)) {
        k += t;
      }
      t = k;
      add(Z.valueOf(t));
    }
    // The eighth term must be a prime cube. It is 3 mod 4, so
    // the ninth term cannot be a square congruent to -1 modulo it.
    long p = 3;
    while ((p * p * p + 1) % t != 0) {
      p = prime.nextPrime(p);
    }
    add(Z.valueOf(p * p * p));
  }
}
