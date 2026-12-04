package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147479 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1100-1111-1100 pattern in any orientation.
 * 1100-1111-1100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147479 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147479() {
    super(1, "1100-1111-1100", Symmetry.QUARTER_TURN);
  }
}
