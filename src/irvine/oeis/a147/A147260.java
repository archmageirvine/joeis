package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147260 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 0001-1101-0111 pattern in any orientation.
 * 0001-1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147260 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147260() {
    super(1, "0001-1101-0111", Symmetry.HALF_TURN);
  }
}
