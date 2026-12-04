package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147207 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1100-0101-0111 pattern in any orientation.
 * 1100-0101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147207 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147207() {
    super(1, "1100-0101-0111", Symmetry.QUARTER_TURN);
  }
}
