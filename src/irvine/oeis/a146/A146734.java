package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146734 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1110-0111-0100 pattern in any orientation.
 * in a 1110-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146734 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146734() {
    super(1, "1110-0111-0100", Symmetry.DIAGONALS);
  }
}
