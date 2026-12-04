package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147411 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1001-1001-1111 pattern in any orientation.
 * 1001-1001-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147411 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147411() {
    super(1, "1001-1001-1111", Symmetry.QUARTER_TURN);
  }
}
