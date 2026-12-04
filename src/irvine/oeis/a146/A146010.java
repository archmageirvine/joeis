package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146010 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 3X3 tee 1,1 1,2 1,3 2,2 3,2 in any orientation.
 * in a 3X3 tee 1,1 1,2 1,3 2,2 3,2 in any orientation.
 * @author Gregory Morse
 */
public class A146010 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146010() {
    super(1, "111-010-010", Symmetry.DIAGONALS);
  }
}
