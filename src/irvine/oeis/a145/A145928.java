package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145928 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a tee 1,1 1,2 1,3 2,2 in any orientation.
 * 1,3 2,2 in any orientation.
 * @author Gregory Morse
 */
public class A145928 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145928() {
    super(1, "111-010", Symmetry.DIAGONAL, true);
  }
}
