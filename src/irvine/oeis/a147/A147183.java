package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147183 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1000-1111-0101 pattern in any orientation.
 * 1000-1111-0101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147183 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147183() {
    super(1, "1000-1111-0101", Symmetry.QUARTER_TURN);
  }
}
