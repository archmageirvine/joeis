package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146146 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in an em 1,1 1,2 2,2 2,3 3,3 in any orientation.
 * only in an em 1,1 1,2 2,2 2,3 3,3 in any orientation.
 * @author Gregory Morse
 */
public class A146146 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146146() {
    super(1, "110-011-001", Symmetry.AXES);
  }
}
