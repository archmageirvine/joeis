package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147259 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 0001-1101-0111 pattern in any orientation.
 * 0001-1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147259 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147259() {
    super(1, "0001-1101-0111", Symmetry.QUARTER_TURN);
  }
}
