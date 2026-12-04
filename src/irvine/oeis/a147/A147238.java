package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147238 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1101-0111-0001 pattern in any orientation.
 * 1101-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147238 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147238() {
    super(1, "1101-0111-0001", Symmetry.HALF_TURN);
  }
}
