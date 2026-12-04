package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147427 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 10101-11111 pattern in any orientation.
 * 10101-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147427 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147427() {
    super(1, "10101-11111", Symmetry.HALF_TURN);
  }
}
