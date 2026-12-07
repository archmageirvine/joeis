package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147246 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1101-0111-0010 pattern in any orientation.
 * 1101-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147246 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147246() {
    super(1, "1101-0111-0010", Symmetry.HALF_TURN);
  }
}
