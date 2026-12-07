package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146835 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1001-1111-0100 pattern in any orientation.
 * in a 1001-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146835 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146835() {
    super(1, "1001-1111-0100", Symmetry.DIAGONALS);
  }
}
