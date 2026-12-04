package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146905 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0010-1110-0111-0100 pattern in any orientation.
 * in a 0010-1110-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146905 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146905() {
    super(1, "0010-1110-0111-0100", Symmetry.DIAGONALS);
  }
}
