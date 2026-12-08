package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147074 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 10000-11111-00001 pattern in any orientation.
 * 10000-11111-00001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147074 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147074() {
    super(1, "10000-11111-00001", Symmetry.HALF_TURN);
  }
}
