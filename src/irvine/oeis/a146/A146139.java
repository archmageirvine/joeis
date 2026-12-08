package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146139 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 5-point barb 1,1 1,2 2,2 2,3 3,2 in any orientation.
 * barb 1,1 1,2 2,2 2,3 3,2 in any orientation.
 * @author Gregory Morse
 */
public class A146139 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146139() {
    super(1, "110-011-010", Symmetry.DIAGONAL, true);
  }
}
