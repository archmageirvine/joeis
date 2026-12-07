package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147342 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0100-0100-1111-0010-0010 pattern in any orientation.
 * in a 0100-0100-1111-0010-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147342 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147342() {
    super(1, "0100-0100-1111-0010-0010", Symmetry.DIAGONALS);
  }
}
