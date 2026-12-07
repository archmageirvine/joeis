package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146795 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0110-0100-1111 pattern in any orientation.
 * in a 0110-0100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146795 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146795() {
    super(1, "0110-0100-1111", Symmetry.DIAGONALS);
  }
}
