package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146921 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0110-1111-0110 pattern in any orientation.
 * in a 0110-1111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146921 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146921() {
    super(1, "0110-1111-0110", Symmetry.DIAGONALS);
  }
}
