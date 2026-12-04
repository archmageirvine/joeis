package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147364 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 01110-11111 pattern in any orientation.
 * in a 01110-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147364 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147364() {
    super(1, "01110-11111", Symmetry.DIAGONALS);
  }
}
