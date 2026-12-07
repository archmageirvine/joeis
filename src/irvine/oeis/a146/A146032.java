package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146032 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 3X3 el 1,1 1,2 1,3 2,3 3,3 in any orientation.
 * only in a 3X3 el 1,1 1,2 1,3 2,3 3,3 in any orientation.
 * @author Gregory Morse
 */
public class A146032 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146032() {
    super(1, "111-001-001", Symmetry.AXES);
  }
}
