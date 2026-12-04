package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145929 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a tee 1,1 1,2 1,3 2,2 in any orientation.
 * in a tee 1,1 1,2 1,3 2,2 in any orientation.
 * @author Gregory Morse
 */
public class A145929 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145929() {
    super(1, "111-010", Symmetry.DIAGONALS);
  }
}
