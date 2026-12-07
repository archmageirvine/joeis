package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146726 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1101-0111 pattern in any orientation.
 * in a 1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146726 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146726() {
    super(1, "1101-0111", Symmetry.DIAGONALS);
  }
}
