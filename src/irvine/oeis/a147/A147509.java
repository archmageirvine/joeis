package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147509 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 11110-01111 pattern in any orientation.
 * in a 11110-01111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147509 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147509() {
    super(1, "11110-01111", Symmetry.DIAGONALS);
  }
}
