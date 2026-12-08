package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147324 Number of n X n binary arrays symmetric under 180 degree rotation with all 1's connected only in a 00100-00100-00100-11111 pattern in any orientation.
 * 00100-00100-00100-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147324 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147324() {
    super(1, "00100-00100-00100-11111", Symmetry.HALF_TURN);
  }
}
