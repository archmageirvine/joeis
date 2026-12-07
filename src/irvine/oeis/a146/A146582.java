package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146582 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0100-1100-0111 pattern in any orientation.
 * in a 0100-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146582 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146582() {
    super(1, "0100-1100-0111", Symmetry.DIAGONALS);
  }
}
