package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147169 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1000-1101-0111 pattern in any orientation.
 * 1000-1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147169 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147169() {
    super(1, "1000-1101-0111", Symmetry.HALF_TURN);
  }
}
