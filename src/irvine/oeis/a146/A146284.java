package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146284 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 111-110-111 pattern in any orientation.
 * in a 111-110-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146284 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146284() {
    super(1, "111-110-111", Symmetry.DIAGONALS);
  }
}
