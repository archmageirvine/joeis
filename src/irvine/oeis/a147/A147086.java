package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147086 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 10001-11111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A147086 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147086() {
    super(1, "10001-11111", Symmetry.DIAGONAL, true);
  }
}
