package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147081 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 10000-11111-10000 pattern in any orientation.
 * 10000-11111-10000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147081 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147081() {
    super(1, "10000-11111-10000", Symmetry.QUARTER_TURN);
  }
}
