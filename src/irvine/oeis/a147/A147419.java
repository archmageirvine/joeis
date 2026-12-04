package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147419 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1001-1111-0110 pattern in any orientation.
 * 1001-1111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147419 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147419() {
    super(1, "1001-1111-0110", Symmetry.QUARTER_TURN);
  }
}
