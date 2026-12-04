package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147501 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1110-0110-0111 pattern in any orientation.
 * in a 1110-0110-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147501 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147501() {
    super(1, "1110-0110-0111", Symmetry.DIAGONALS);
  }
}
