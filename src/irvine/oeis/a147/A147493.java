package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147493 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 11101-10111 pattern in any orientation.
 * in a 11101-10111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147493 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147493() {
    super(1, "11101-10111", Symmetry.DIAGONALS);
  }
}
