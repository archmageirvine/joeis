package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147177 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1000-1111-0010-0010 pattern in any orientation.
 * 1000-1111-0010-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147177 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147177() {
    super(1, "1000-1111-0010-0010", Symmetry.HALF_TURN);
  }
}
