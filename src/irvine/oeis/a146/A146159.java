package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146159 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only either as two by three or three by two blocks.
 * two by three or three by two blocks.
 * @author Gregory Morse
 */
public class A146159 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146159() {
    super(1, "111-111", Symmetry.HALF_TURN, true);
  }
}
