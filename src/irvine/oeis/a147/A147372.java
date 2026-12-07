package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147372 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0111-1100-0111 pattern in any orientation.
 * in a 0111-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147372 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147372() {
    super(1, "0111-1100-0111", Symmetry.DIAGONALS);
  }
}
