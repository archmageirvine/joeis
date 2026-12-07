package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147191 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 11000-01110-00011 pattern in any orientation.
 * 11000-01110-00011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147191 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147191() {
    super(1, "11000-01110-00011", Symmetry.QUARTER_TURN);
  }
}
