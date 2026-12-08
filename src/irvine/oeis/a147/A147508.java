package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147508 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 11110-01111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A147508 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147508() {
    super(1, "11110-01111", Symmetry.DIAGONAL, true);
  }
}
