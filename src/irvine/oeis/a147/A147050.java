package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147050 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 0100-1100-0111-0010 pattern in any orientation.
 * 0100-1100-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147050 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147050() {
    super(1, "0100-1100-0111-0010", Symmetry.HALF_TURN);
  }
}
