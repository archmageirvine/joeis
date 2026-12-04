package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147412 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1001-1001-1111 pattern in any orientation.
 * 1001-1001-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147412 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147412() {
    super(1, "1001-1001-1111", Symmetry.HALF_TURN);
  }
}
