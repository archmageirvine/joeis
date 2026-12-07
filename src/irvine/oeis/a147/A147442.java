package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147442 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1010-1111-1010 pattern in any orientation.
 * 1010-1111-1010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147442 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147442() {
    super(1, "1010-1111-1010", Symmetry.QUARTER_TURN);
  }
}
