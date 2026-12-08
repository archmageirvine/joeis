package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146033 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 3X3 el 1,1 1,2 1,3 2,3 3,3 in any orientation.
 * 1,2 1,3 2,3 3,3 in any orientation.
 * @author Gregory Morse
 */
public class A146033 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146033() {
    super(1, "111-001-001", Symmetry.DIAGONAL, true);
  }
}
