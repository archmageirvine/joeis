package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147235 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1101-0111-0001 pattern in any orientation.
 * in a 1101-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147235 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147235() {
    super(1, "1101-0111-0001", Symmetry.DIAGONALS);
  }
}
