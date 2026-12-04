package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147055 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0100-1101-0111 pattern in any orientation.
 * in a 0100-1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147055 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147055() {
    super(1, "0100-1101-0111", Symmetry.DIAGONALS);
  }
}
