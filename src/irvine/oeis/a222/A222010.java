package irvine.oeis.a222;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A222010 Dimensions of spheres that admit continuous multiplications with unit element.
 * @author Georg Fischer, Gregory Morse
 */
public class A222010 extends FiniteSequence {

  /** Construct the sequence. */
  public A222010() {
    super(0, FINITE, new Z[0]);
    for (int k = 0; k <= 3; ++k) {
      add(Z.ONE.shiftLeft(k).subtract(1));
    }
  }
}
