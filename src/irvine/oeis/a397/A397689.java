package irvine.oeis.a397;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A397689 Irregular triangle read by rows: let p be the least prime such that k*(k + 1)*(k + 2)/3 + p produces primes for k=0..n-1 and a composite for k=n, the n-th row gives the list of primes for k=0..n-1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A397689 extends FiniteSequence {

  private static long term(final long p, final int k) {
    return p + k * (k + 1) * (k + 2) / 3;
  }

  /** Construct the sequence. */
  public A397689() {
    super(1, FINITE, new Z[0]);
    // Modulo 3 the run ends by k = 1 or 4 unless p = 3, which gives a run of six.
    final Fast prime = new Fast();
    final long[] first = new long[7];
    int missing = 5;
    for (long p = 2; missing > 0; p = prime.nextPrime(p)) {
      int n = 1;
      while (prime.isPrime(term(p, n))) {
        ++n;
      }
      if (first[n] == 0) {
        first[n] = p;
        --missing;
      }
    }
    for (int n = 1; n < first.length; ++n) {
      if (first[n] != 0) {
        for (int k = 0; k < n; ++k) {
          add(Z.valueOf(term(first[n], k)));
        }
      }
    }
  }
}
