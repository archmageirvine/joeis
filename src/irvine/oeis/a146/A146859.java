package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146859 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1101-0111-0100 pattern in any orientation.
 * in a 1101-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146859 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146859() {
    super(1, "1101-0111-0100", Symmetry.DIAGONALS);
  }
}
