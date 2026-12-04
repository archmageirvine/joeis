package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147229 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 11011-01110 pattern in any orientation.
 * 11011-01110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147229 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147229() {
    super(1, "11011-01110", Symmetry.QUARTER_TURN);
  }
}
