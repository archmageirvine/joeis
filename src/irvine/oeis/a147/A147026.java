package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147026 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 01000-11111-01000 pattern in any orientation.
 * 01000-11111-01000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147026 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147026() {
    super(1, "01000-11111-01000", Symmetry.HALF_TURN);
  }
}
