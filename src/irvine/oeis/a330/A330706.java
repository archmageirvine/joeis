package irvine.oeis.a330;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A330706 Numbers m such that the prime factorization of m! contains no composite exponents.
 * @author Georg Fischer, Gregory Morse
 */
public class A330706 extends FiniteSequence {

  /** Construct the sequence. */
  public A330706() {
    super(1, FINITE, new Z[0]);
    // For n >= 125, Nagura gives a prime p between n/5 and n/4, with valuation 4 in n!.
    final Fast prime = new Fast();
    for (int n = 1; n < 125; ++n) {
      boolean ok = true;
      for (long p = 2; p <= n; p = prime.nextPrime(p)) {
        int e = 0;
        for (long m = n / p; m != 0; m /= p) {
          e += m;
        }
        if (e > 1 && !prime.isPrime(e)) {
          ok = false;
          break;
        }
      }
      if (ok) {
        add(Z.valueOf(n));
      }
    }
  }
}
