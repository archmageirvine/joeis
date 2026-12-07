package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146433 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 101-111-101 pattern in any orientation.
 * in a 101-111-101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146433 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146433() {
    super(1, "101-111-101", Symmetry.DIAGONALS);
  }
}
