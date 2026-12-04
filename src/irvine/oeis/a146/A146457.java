package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146457 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1100-0111-0010 pattern in any orientation.
 * in a 1100-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146457 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146457() {
    super(1, "1100-0111-0010", Symmetry.DIAGONALS);
  }
}
