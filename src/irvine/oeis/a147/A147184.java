package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147184 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1000-1111-0101 pattern in any orientation.
 * 1000-1111-0101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147184 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147184() {
    super(1, "1000-1111-0101", Symmetry.HALF_TURN);
  }
}
