package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146015 Number of n X n binary arrays with all ones connected only in a 2X4 el 1,1 1,2 1,3 1,4 2,4 with any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146015 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146015() {
    super(1, "1111-0001", Symmetry.NONE);
  }
}
