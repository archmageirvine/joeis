package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147145 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1000-1100-0110-0011 pattern in any orientation.
 * 1000-1100-0110-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147145 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147145() {
    super(1, "1000-1100-0110-0011", Symmetry.QUARTER_TURN);
  }
}
