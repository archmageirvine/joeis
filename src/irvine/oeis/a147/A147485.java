package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147485 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 11011-01110-00100 pattern in any orientation.
 * in a 11011-01110-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147485 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147485() {
    super(1, "11011-01110-00100", Symmetry.DIAGONALS);
  }
}
