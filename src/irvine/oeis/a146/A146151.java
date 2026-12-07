package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146151 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in an em 1,1 1,2 2,2 2,3 3,3 in any orientation.
 * 1,1 1,2 2,2 2,3 3,3 in any orientation.
 * @author Gregory Morse
 */
public class A146151 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146151() {
    super(1, "110-011-001", Symmetry.HALF_TURN);
  }
}
