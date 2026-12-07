package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147073 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 10000-11111-00001 pattern in any orientation.
 * 10000-11111-00001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147073 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147073() {
    super(1, "10000-11111-00001", Symmetry.QUARTER_TURN);
  }
}
