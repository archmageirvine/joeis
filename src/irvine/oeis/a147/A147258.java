package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147258 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0001-1101-0111 pattern in any orientation.
 * in a 0001-1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147258 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147258() {
    super(1, "0001-1101-0111", Symmetry.DIAGONALS);
  }
}
