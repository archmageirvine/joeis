package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146147 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in an em 1,1 1,2 2,2 2,3 3,3 in any orientation.
 * 2,2 2,3 3,3 in any orientation.
 * @author Gregory Morse
 */
public class A146147 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146147() {
    super(1, "110-011-001", Symmetry.DIAGONAL, true);
  }
}
