package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147440 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1010-1111-1010 pattern in any orientation.
 * in a 1010-1111-1010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147440 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147440() {
    super(1, "1010-1111-1010", Symmetry.DIAGONALS);
  }
}
