package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147089 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 10001-11111 pattern in any orientation.
 * 10001-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147089 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147089() {
    super(1, "10001-11111", Symmetry.QUARTER_TURN);
  }
}
