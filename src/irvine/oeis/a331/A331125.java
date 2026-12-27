package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a327.A327802;

/**
 * A331125 Numbers k such that there is no prime p between k and (9/8)k, exclusive.
 * @author Georg Fischer, Gregory Morse
 */
public class A331125 extends FiniteSequence {

  /** Construct the sequence. */
  public A331125() {
    super(1, FINITE, new Z[0]);
    // Breusch proved that all these intervals contain primes from k = 48 onwards.
    final A327802 counts = new A327802();
    for (int k = 1; k < 48; ++k) {
      if (counts.next().isZero()) {
        add(Z.valueOf(k));
      }
    }
  }
}
