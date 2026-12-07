package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147105 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1000-1000-1100-0111 pattern in any orientation.
 * 1000-1000-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147105 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147105() {
    super(1, "1000-1000-1100-0111", Symmetry.QUARTER_TURN);
  }
}
