package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147265 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0100-1100-0111-0001 pattern in any orientation.
 * in a 0100-1100-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147265 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147265() {
    super(1, "0100-1100-0111-0001", Symmetry.DIAGONALS);
  }
}
