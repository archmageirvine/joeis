package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147473 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1100-1111-0100-0100 pattern in any orientation.
 * 1100-1111-0100-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147473 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147473() {
    super(1, "1100-1111-0100-0100", Symmetry.QUARTER_TURN);
  }
}
