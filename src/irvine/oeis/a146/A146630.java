package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146630 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1010-1111-0010 pattern in any orientation.
 * in a 1010-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146630 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146630() {
    super(1, "1010-1111-0010", Symmetry.DIAGONALS);
  }
}
