package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147215 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1100-0111-0011 pattern in any orientation.
 * 1100-0111-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147215 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147215() {
    super(1, "1100-0111-0011", Symmetry.QUARTER_TURN);
  }
}
