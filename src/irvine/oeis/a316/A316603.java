package irvine.oeis.a316;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A316603 Double prime times.
 * @author Georg Fischer, Gregory Morse
 */
public class A316603 extends FiniteSequence {

  /** Construct the sequence. */
  public A316603() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    for (int h = 0; h < 24; ++h) {
      for (int m = 0; m < 60; ++m) {
        final int t = 100 * h + m;
        if (prime.isPrime(t) && prime.isPrime((t + 1200) % 2400)) {
          add(Z.valueOf(t));
        }
      }
    }
  }
}
