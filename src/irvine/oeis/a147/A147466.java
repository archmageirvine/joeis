package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147466 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1100-1111-0011 pattern in any orientation.
 * 1100-1111-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147466 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147466() {
    super(1, "1100-1111-0011", Symmetry.HALF_TURN);
  }
}
