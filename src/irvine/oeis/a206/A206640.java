package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a060.A060432;

/**
 * A206640 Primes in A060432.
 * @author Georg Fischer, Gregory Morse
 */
public class A206640 extends FiniteSequence {

  /** Construct the sequence. */
  public A206640() {
    super(1, FINITE, new Z[0]);
    // In the block of k copies of k each partial sum is divisible by k/gcd(k, 6).
    // For k > 6 this gives a proper divisor.
    final A060432 sums = new A060432();
    for (int j = 1; j <= 6 * 7 / 2; ++j) {
      final Z s = sums.next();
      if (s.isProbablePrime()) {
        add(s);
      }
    }
  }
}
