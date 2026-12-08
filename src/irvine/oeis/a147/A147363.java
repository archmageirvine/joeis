package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147363 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 01110-11111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A147363 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147363() {
    super(1, "01110-11111", Symmetry.DIAGONAL, true);
  }
}
