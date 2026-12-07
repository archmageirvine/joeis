package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146220 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 101-111-010 pattern in any orientation.
 * in a 101-111-010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146220 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146220() {
    super(1, "101-111-010", Symmetry.DIAGONALS);
  }
}
