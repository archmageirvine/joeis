package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147458 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 11000-01111-11000 pattern in any orientation.
 * 11000-01111-11000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147458 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147458() {
    super(1, "11000-01111-11000", Symmetry.QUARTER_TURN);
  }
}
