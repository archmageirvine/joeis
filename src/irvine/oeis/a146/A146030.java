package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146030 Number of n X n binary arrays with all 1's connected only in a 3 X 3 el 1,1 1,2 1,3 2,3 3,3 in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146030 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146030() {
    super(1, "111-001-001", Symmetry.NONE);
  }
}
