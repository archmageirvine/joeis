package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146192 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 101-111-100 pattern in any orientation.
 * in a 101-111-100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146192 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146192() {
    super(1, "101-111-100", Symmetry.DIAGONALS);
  }
}
