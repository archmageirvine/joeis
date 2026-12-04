package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147456 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 11000-01111-11000 pattern in any orientation.
 * in a 11000-01111-11000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147456 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147456() {
    super(1, "11000-01111-11000", Symmetry.DIAGONALS);
  }
}
