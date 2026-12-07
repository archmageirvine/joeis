package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147245 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1101-0111-0010 pattern in any orientation.
 * 1101-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147245 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147245() {
    super(1, "1101-0111-0010", Symmetry.QUARTER_TURN);
  }
}
