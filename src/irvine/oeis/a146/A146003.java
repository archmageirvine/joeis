package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146003 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 3X3 plus 2,1 2,2 2,3 1,2 3,2.
 * plus 2,1 2,2 2,3 1,2 3,2.
 * @author Gregory Morse
 */
public class A146003 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146003() {
    super(1, "010-111-010", Symmetry.QUARTER_TURN);
  }
}
