package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145954 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a zee 1,1 1,2 2,2 2,3 in any orientation.
 * only in a zee 1,1 1,2 2,2 2,3 in any orientation.
 * @author Gregory Morse
 */
public class A145954 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145954() {
    super(1, "110-011", Symmetry.AXES);
  }
}
