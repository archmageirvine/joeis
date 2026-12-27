package irvine.oeis.a234;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a104.A104272;

/**
 * A234321 Positive integers that are not the sum of distinct Ramanujan primes.
 * @author Georg Fischer, Gregory Morse
 */
public class A234321 extends FiniteSequence {

  /** Construct the sequence. */
  public A234321() {
    super(1, FINITE, new Z[0]);
    // By Paksoy every integer above 122 is representable.
    final A104272 primes = new A104272();
    Z sums = Z.ONE;
    for (int p = primes.next().intValue(); p <= 122; p = primes.next().intValue()) {
      sums = sums.or(sums.shiftLeft(p));
    }
    for (int k = 1; k <= 122; ++k) {
      if (!sums.testBit(k)) {
        add(Z.valueOf(k));
      }
    }
  }
}
