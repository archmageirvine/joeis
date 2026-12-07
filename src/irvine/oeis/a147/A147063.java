package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147063 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 01010-11111 pattern in any orientation.
 * in a 01010-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147063 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147063() {
    super(1, "01010-11111", Symmetry.DIAGONALS);
  }
}
