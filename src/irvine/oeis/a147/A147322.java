package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147322 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 00100-00100-00100-11111 pattern in any orientation.
 * in a 00100-00100-00100-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147322 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147322() {
    super(1, "00100-00100-00100-11111", Symmetry.DIAGONALS);
  }
}
