package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146999 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 00100-00100-11111 pattern in any orientation.
 * in a 00100-00100-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146999 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146999() {
    super(1, "00100-00100-11111", Symmetry.DIAGONALS);
  }
}
