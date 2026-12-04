package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146779 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0010-1010-1111 pattern in any orientation.
 * in a 0010-1010-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146779 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146779() {
    super(1, "0010-1010-1111", Symmetry.DIAGONALS);
  }
}
