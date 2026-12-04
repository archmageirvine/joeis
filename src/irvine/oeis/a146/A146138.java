package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146138 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 5-point barb 1,1 1,2 2,2 2,3 3,2 in any orientation.
 * only in a 5-point barb 1,1 1,2 2,2 2,3 3,2 in any orientation.
 * @author Gregory Morse
 */
public class A146138 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146138() {
    super(1, "110-011-010", Symmetry.AXES);
  }
}
