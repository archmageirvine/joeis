package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147503 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1110-0110-0111 pattern in any orientation.
 * 1110-0110-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147503 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147503() {
    super(1, "1110-0110-0111", Symmetry.QUARTER_TURN);
  }
}
