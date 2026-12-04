package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147478 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1100-1111-1100 pattern in any orientation.
 * in a 1100-1111-1100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147478 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147478() {
    super(1, "1100-1111-1100", Symmetry.DIAGONALS);
  }
}
