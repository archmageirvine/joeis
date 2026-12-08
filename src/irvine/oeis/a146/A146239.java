package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146239 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 110-111-001 pattern in any orientation.
 * 110-111-001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146239 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146239() {
    super(1, "110-111-001", Symmetry.HALF_TURN);
  }
}
