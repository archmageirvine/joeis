package irvine.oeis.a048;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A048597 Very round numbers: reduced residue system consists of only primes and 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A048597 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param powers allow powers of primes
   */
  protected A048597(final boolean powers) {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    // The bound for prime powers (Greathouse, A051250) covers both cases.
    for (int n = 1; n <= 420; ++n) {
      long p = 2;
      while (n % p == 0) {
        p = prime.nextPrime(p);
      }
      long q = p;
      if (powers) {
        do {
          q = prime.nextPrime(q);
        } while (n % q == 0);
      }
      // p*q is the least forbidden number coprime to n.
      if (p * q > n) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A048597() {
    this(false);
  }
}
