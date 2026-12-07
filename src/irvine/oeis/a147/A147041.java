package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147041 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 0100-0100-1111-0100 pattern in any orientation.
 * 0100-0100-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147041 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147041() {
    super(1, "0100-0100-1111-0100", Symmetry.QUARTER_TURN);
  }
}
