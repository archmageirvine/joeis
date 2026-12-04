package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146016 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 2X4 el 1,1 1,2 1,3 1,4 2,4 with any orientation.
 * el 1,1 1,2 1,3 1,4 2,4 with any orientation.
 * @author Gregory Morse
 */
public class A146016 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146016() {
    super(1, "1111-0001", Symmetry.HORIZONTAL);
  }
}
