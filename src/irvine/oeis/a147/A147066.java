package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147066 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 01010-11111 pattern in any orientation.
 * 01010-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147066 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147066() {
    super(1, "01010-11111", Symmetry.HALF_TURN);
  }
}
