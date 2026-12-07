package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146929 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1001-1111-1001 pattern in any orientation.
 * in a 1001-1111-1001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146929 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146929() {
    super(1, "1001-1111-1001", Symmetry.DIAGONALS);
  }
}
