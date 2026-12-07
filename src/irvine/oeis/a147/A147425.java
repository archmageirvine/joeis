package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147425 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 10101-11111 pattern in any orientation.
 * in a 10101-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147425 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147425() {
    super(1, "10101-11111", Symmetry.DIAGONALS);
  }
}
