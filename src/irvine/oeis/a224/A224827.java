package irvine.oeis.a224;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A224827 Primes p such that prime(floor(p/10) + (p mod 10)) = p.
 * @author Georg Fischer, Gregory Morse
 */
public class A224827 extends FiniteSequence {

  /** Construct the sequence. */
  public A224827() {
    super(1, FINITE, new Z[0]);
    // For index k >= exp(10), prime(k) > k*log(k) >= 10*k.
    final Fast prime = new Fast();
    long p = 1;
    for (int k = 1; k < Math.exp(10); ++k) {
      p = prime.nextPrime(p);
      if (p / 10 + p % 10 == k) {
        add(Z.valueOf(p));
      }
    }
  }
}
