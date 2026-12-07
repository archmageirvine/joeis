package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146017 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 2X4 el 1,1 1,2 1,3 1,4 2,4 with any orientation.
 * only in a 2X4 el 1,1 1,2 1,3 1,4 2,4 with any orientation.
 * @author Gregory Morse
 */
public class A146017 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146017() {
    super(1, "1111-0001", Symmetry.AXES);
  }
}
