package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147435 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1010-1111-0101 pattern in any orientation.
 * 1010-1111-0101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147435 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147435() {
    super(1, "1010-1111-0101", Symmetry.HALF_TURN);
  }
}
