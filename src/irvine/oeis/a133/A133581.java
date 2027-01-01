package irvine.oeis.a133;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.oeis.a000.A000040;
import irvine.oeis.a051.A051037;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A133581 (k^2)-th k-smooth number for k = prime(n).
 * @author Gregory Morse
 */
public class A133581 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A133581() {
    super(1, new A000040(), p -> {
      final Fast primes = new Fast();
      final int[] factors = new int[Functions.PRIME_PI.i(p)];
      long q = 1;
      for (int k = 0; k < factors.length; ++k) {
        q = primes.nextPrime(q);
        factors[k] = Math.toIntExact(q);
      }
      return new A051037(factors).skip(p.square().intValueExact() - 1).next();
    });
  }
}
