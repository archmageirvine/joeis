package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147119 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1000-1000-1111-0100 pattern in any orientation.
 * in a 1000-1000-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147119 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147119() {
    super(1, "1000-1000-1111-0100", Symmetry.DIAGONALS);
  }
}
