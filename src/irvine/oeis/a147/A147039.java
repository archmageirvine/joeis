package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147039 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 0100-0100-1111-0100 pattern in any orientation.
 * in a 0100-0100-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147039 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147039() {
    super(1, "0100-0100-1111-0100", Symmetry.DIAGONALS);
  }
}
