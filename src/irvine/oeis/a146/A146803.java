package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146803 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0110-1100-0111 pattern in any orientation.
 * in a 0110-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146803 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146803() {
    super(1, "0110-1100-0111", Symmetry.DIAGONALS);
  }
}
