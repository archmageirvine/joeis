package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146937 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1111-1111 pattern in any orientation.
 * in a 1111-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146937 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146937() {
    super(1, "1111-1111", Symmetry.DIAGONALS);
  }
}
