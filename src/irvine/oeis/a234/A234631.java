package irvine.oeis.a234;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A234631 Timestamps Hmmss where H,mm,ss are three consecutive primes, 0 &lt; H &lt; 24.
 * @author Georg Fischer, Gregory Morse
 */
public class A234631 extends FiniteSequence {

  /** Construct the sequence. */
  public A234631() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    for (long h = 2; h < 24; h = prime.nextPrime(h)) {
      final long m = prime.nextPrime(h);
      add(Z.valueOf(10000 * h + 100 * m + prime.nextPrime(m)));
    }
  }
}
