package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146063 Number of n X n binary arrays with all ones connected only in a 5-point zee 1,1 2,1 2,2 2,3 3,3 in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146063 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146063() {
    super(1, "100-111-001", Symmetry.NONE);
  }
}
