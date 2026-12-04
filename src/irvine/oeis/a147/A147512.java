package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147512 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 11110-01111 pattern in any orientation.
 * 11110-01111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147512 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147512() {
    super(1, "11110-01111", Symmetry.HALF_TURN);
  }
}
