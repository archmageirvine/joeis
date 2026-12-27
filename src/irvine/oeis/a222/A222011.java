package irvine.oeis.a222;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A222011 Dimensions of finite-dimensional real division algebras.
 * @author Georg Fischer, Gregory Morse
 */
public class A222011 extends FiniteSequence {

  /** Construct the sequence. */
  public A222011() {
    super(0, FINITE, new Z[0]);
    for (int k = 0; k <= 3; ++k) {
      add(Z.ONE.shiftLeft(k));
    }
  }
}
