package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147396 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1000-1000-1111-0001-0001 pattern in any orientation.
 * 1000-1000-1111-0001-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147396 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147396() {
    super(1, "1000-1000-1111-0001-0001", Symmetry.HALF_TURN);
  }
}
