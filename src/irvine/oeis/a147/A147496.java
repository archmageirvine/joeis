package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147496 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 11101-10111 pattern in any orientation.
 * 11101-10111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147496 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147496() {
    super(1, "11101-10111", Symmetry.HALF_TURN);
  }
}
