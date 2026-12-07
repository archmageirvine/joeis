package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146175 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 110-100-111 pattern in any orientation.
 * in a 110-100-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146175 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146175() {
    super(1, "110-100-111", Symmetry.DIAGONALS);
  }
}
