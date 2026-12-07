package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146425 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1010-1111 pattern in any orientation.
 * in a 1010-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146425 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146425() {
    super(1, "1010-1111", Symmetry.DIAGONALS);
  }
}
