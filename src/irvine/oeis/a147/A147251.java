package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147251 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 11100-00100-00111 pattern in any orientation.
 * in a 11100-00100-00111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147251 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147251() {
    super(1, "11100-00100-00111", Symmetry.DIAGONALS);
  }
}
