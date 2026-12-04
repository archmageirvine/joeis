package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146148 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in an em 1,1 1,2 2,2 2,3 3,3 in any orientation.
 * in an em 1,1 1,2 2,2 2,3 3,3 in any orientation.
 * @author Gregory Morse
 */
public class A146148 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146148() {
    super(1, "110-011-001", Symmetry.DIAGONALS);
  }
}
