package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146136 Number of n X n binary arrays with all ones connected only in a 5-point barb 1,1 1,2 2,2 2,3 3,2 in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146136 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146136() {
    super(1, "110-011-010", Symmetry.NONE);
  }
}
