package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145956 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a zee 1,1 1,2 2,2 2,3 in any orientation.
 * in a zee 1,1 1,2 2,2 2,3 in any orientation.
 * @author Gregory Morse
 */
public class A145956 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145956() {
    super(1, "110-011", Symmetry.DIAGONALS);
  }
}
