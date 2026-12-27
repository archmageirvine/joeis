package irvine.oeis.a236;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A236469 Primes p such that pi(p) = floor(p/10), where pi is the prime counting function.
 * @author Georg Fischer, Gregory Morse
 */
public class A236469 extends FiniteSequence {

  /** Construct the sequence. */
  public A236469() {
    super(1, FINITE, new Z[0]);
    // For k >= exp(11), prime(k) > k*log(k) >= 11*k.
    final Fast prime = new Fast();
    long p = 1;
    for (int k = 1; k < Math.exp(11); ++k) {
      p = prime.nextPrime(p);
      if (p / 10 == k) {
        add(Z.valueOf(p));
      }
    }
  }
}
