package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145999 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 3 X 3 plus 2,1 2,2 2,3 1,2 3,2.
 * only in a 3 X 3 plus 2,1 2,2 2,3 1,2 3,2.
 * @author Gregory Morse
 */
public class A145999 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145999() {
    super(1, "010-111-010", Symmetry.AXES);
  }
}
