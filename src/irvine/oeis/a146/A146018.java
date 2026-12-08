package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146018 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 2X4 el 1,1 1,2 1,3 1,4 2,4 with any orientation.
 * 1,2 1,3 1,4 2,4 with any orientation.
 * @author Gregory Morse
 */
public class A146018 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146018() {
    super(1, "1111-0001", Symmetry.DIAGONAL, true);
  }
}
