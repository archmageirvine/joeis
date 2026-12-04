package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147375 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 0111-1100-0111 pattern in any orientation.
 * 0111-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147375 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147375() {
    super(1, "0111-1100-0111", Symmetry.HALF_TURN);
  }
}
