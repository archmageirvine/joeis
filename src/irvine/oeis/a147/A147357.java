package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147357 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0110-0110-1111 pattern in any orientation.
 * in a 0110-0110-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147357 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147357() {
    super(1, "0110-0110-1111", Symmetry.DIAGONALS);
  }
}
