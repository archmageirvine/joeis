package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147459 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 11000-01111-11000 pattern in any orientation.
 * 11000-01111-11000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147459 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147459() {
    super(1, "11000-01111-11000", Symmetry.HALF_TURN);
  }
}
