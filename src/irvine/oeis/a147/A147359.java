package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147359 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 0110-0110-1111 pattern in any orientation.
 * 0110-0110-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147359 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147359() {
    super(1, "0110-0110-1111", Symmetry.HALF_TURN);
  }
}
