package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146004 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 3X3 plus 2,1 2,2 2,3 1,2 3,2.
 * plus 2,1 2,2 2,3 1,2 3,2.
 * @author Gregory Morse
 */
public class A146004 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146004() {
    super(1, "010-111-010", Symmetry.HALF_TURN);
  }
}
