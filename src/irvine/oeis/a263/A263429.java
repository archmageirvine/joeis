package irvine.oeis.a263;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a244.A244919;

/**
 * A263429 Smallest prime p such that binomial(2*p-1, p-1) == 1 (mod p^n), or 0 if no such p exists.
 * @author Georg Fischer
 */
public class A263429 extends LambdaSequence {

  /** Construct the sequence. */
  public A263429() {
    super(1, n -> {
      // Search for a witness; a zero would require a nonexistence proof.
      final Fast prime = new Fast();
      for (long p = 2; ; p = prime.nextPrime(p)) {
        if (A244919.exponent(p).longValueExact() >= n) {
          return Z.valueOf(p);
        }
      }
    });
  }
}
