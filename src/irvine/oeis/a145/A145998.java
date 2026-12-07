package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145998 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 3X3 plus 2,1 2,2 2,3 1,2 3,2.
 * plus 2,1 2,2 2,3 1,2 3,2.
 * @author Gregory Morse
 */
public class A145998 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145998() {
    super(1, "010-111-010", Symmetry.HORIZONTAL);
  }
}
