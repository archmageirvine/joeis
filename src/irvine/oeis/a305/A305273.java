package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a048.A048981;

/**
 * A305273 Numbers k in A048981 for which the ring Z[sqrt(k)] is not a UFD.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A305273 extends FiniteSequence {

  /** Construct the sequence. */
  public A305273() {
    super(1, FINITE, new int[0]);
    // The full ring of integers is norm-Euclidean. For k = 1 mod 4,
    // Z[sqrt(k)] is a proper suborder and is not integrally closed.
    final A048981 fields = new A048981();
    Z k;
    while ((k = fields.next()) != null) {
      if (Math.floorMod(k.intValueExact(), 4) == 1) {
        add(k);
      }
    }
  }
}
