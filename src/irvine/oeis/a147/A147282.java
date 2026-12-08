package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147282 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1000-1100-0111-0001 pattern in any orientation.
 * 1000-1100-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147282 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147282() {
    super(1, "1000-1100-0111-0001", Symmetry.HALF_TURN);
  }
}
