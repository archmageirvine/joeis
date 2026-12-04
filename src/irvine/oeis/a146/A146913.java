package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146913 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0100-1110-0111-0010 pattern in any orientation.
 * in a 0100-1110-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146913 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146913() {
    super(1, "0100-1110-0111-0010", Symmetry.DIAGONALS);
  }
}
