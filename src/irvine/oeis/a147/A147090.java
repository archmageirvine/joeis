package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147090 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 10001-11111 pattern in any orientation.
 * 10001-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147090 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147090() {
    super(1, "10001-11111", Symmetry.HALF_TURN);
  }
}
