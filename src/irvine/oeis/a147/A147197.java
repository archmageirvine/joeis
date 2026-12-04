package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147197 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1100-0100-0111-0001 pattern in any orientation.
 * in a 1100-0100-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147197 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147197() {
    super(1, "1100-0100-0111-0001", Symmetry.DIAGONALS);
  }
}
