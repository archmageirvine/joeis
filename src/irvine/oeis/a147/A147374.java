package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147374 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 0111-1100-0111 pattern in any orientation.
 * 0111-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147374 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147374() {
    super(1, "0111-1100-0111", Symmetry.QUARTER_TURN);
  }
}
