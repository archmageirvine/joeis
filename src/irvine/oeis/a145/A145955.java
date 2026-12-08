package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145955 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a zee 1,1 1,2 2,2 2,3 in any orientation.
 * 2,2 2,3 in any orientation.
 * @author Gregory Morse
 */
public class A145955 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145955() {
    super(1, "110-011", Symmetry.DIAGONAL, true);
  }
}
