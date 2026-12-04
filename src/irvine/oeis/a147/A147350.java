package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147350 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 01010-11111-00100 pattern in any orientation.
 * in a 01010-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147350 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147350() {
    super(1, "01010-11111-00100", Symmetry.DIAGONALS);
  }
}
