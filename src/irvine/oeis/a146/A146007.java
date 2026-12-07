package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146007 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 3 X 3 tee 1,1 1,2 1,3 2,2 3,2 in any orientation.
 * 3 tee 1,1 1,2 1,3 2,2 3,2 in any orientation.
 * @author Gregory Morse
 */
public class A146007 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146007() {
    super(1, "111-010-010", Symmetry.HORIZONTAL);
  }
}
