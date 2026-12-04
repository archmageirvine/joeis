package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147182 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1000-1111-0101 pattern in any orientation.
 * in a 1000-1111-0101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147182 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147182() {
    super(1, "1000-1111-0101", Symmetry.DIAGONALS);
  }
}
