package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146590 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0110-1111-0100 pattern in any orientation.
 * in a 0110-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146590 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146590() {
    super(1, "0110-1111-0100", Symmetry.DIAGONALS);
  }
}
