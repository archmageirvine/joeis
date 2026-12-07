package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147417 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1001-1111-0110 pattern in any orientation.
 * in a 1001-1111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147417 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147417() {
    super(1, "1001-1111-0110", Symmetry.DIAGONALS);
  }
}
