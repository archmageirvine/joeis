package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147058 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 0100-1101-0111 pattern in any orientation.
 * 0100-1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147058 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147058() {
    super(1, "0100-1101-0111", Symmetry.HALF_TURN);
  }
}
