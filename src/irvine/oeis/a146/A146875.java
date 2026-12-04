package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146875 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1110-0100-0111 pattern in any orientation.
 * in a 1110-0100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146875 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146875() {
    super(1, "1110-0100-0111", Symmetry.DIAGONALS);
  }
}
