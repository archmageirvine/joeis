package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146186 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 110-111-100 pattern in any orientation.
 * 110-111-100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146186 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146186() {
    super(1, "110-111-100", Symmetry.QUARTER_TURN);
  }
}
