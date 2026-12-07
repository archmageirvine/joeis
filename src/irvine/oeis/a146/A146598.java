package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146598 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1000-1000-1111 pattern in any orientation.
 * in a 1000-1000-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146598 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146598() {
    super(1, "1000-1000-1111", Symmetry.DIAGONALS);
  }
}
