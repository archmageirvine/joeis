package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147388 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 10001-11111-00100 pattern in any orientation.
 * in a 10001-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147388 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147388() {
    super(1, "10001-11111-00100", Symmetry.DIAGONALS);
  }
}
