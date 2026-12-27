package irvine.oeis.a240;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A240670 Numbers n for which all exponents in the prime power factorization of (2*n)! are odious (A000069).
 * @author Georg Fischer, Gregory Morse
 */
public class A240670 extends FiniteSequence {

  /** Construct the sequence. */
  public A240670() {
    super(1, FINITE, new Z[0]);
    // For n >= 50, Nagura gives a prime p in (n/2, 3n/5), with v_p((2n)!) = 3.
    final Fast prime = new Fast();
    for (int n = 1; n < 50; ++n) {
      boolean ok = true;
      for (long p = 2; p <= 2L * n; p = prime.nextPrime(p)) {
        int e = 0;
        for (long d = p; d <= 2L * n; d *= p) {
          e += 2 * n / d;
        }
        if ((Integer.bitCount(e) & 1) == 0) {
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
