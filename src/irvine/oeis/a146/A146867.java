package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146867 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1101-1111 pattern in any orientation.
 * in a 1101-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146867 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146867() {
    super(1, "1101-1111", Symmetry.DIAGONALS);
  }
}
