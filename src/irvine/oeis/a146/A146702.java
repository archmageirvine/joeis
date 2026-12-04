package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146702 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1100-1111-0010 pattern in any orientation.
 * in a 1100-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146702 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146702() {
    super(1, "1100-1111-0010", Symmetry.DIAGONALS);
  }
}
