package irvine.oeis.a025;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A025489 Numbers on backgammon doubling cube.
 * @author Georg Fischer, Gregory Morse
 */
public class A025489 extends FiniteSequence {

  /** Construct the sequence. */
  public A025489() {
    super(1, FINITE, new Z[0]);
    for (int k = 1; k <= 6; ++k) {
      add(Z.ONE.shiftLeft(k));
    }
  }
}
