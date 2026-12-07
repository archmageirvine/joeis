package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147495 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 11101-10111 pattern in any orientation.
 * 11101-10111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147495 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147495() {
    super(1, "11101-10111", Symmetry.QUARTER_TURN);
  }
}
