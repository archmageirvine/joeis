package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147455 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 11000-01111-11000 pattern in any orientation.
 * 11000-01111-11000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147455 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147455() {
    super(1, "11000-01111-11000", Symmetry.DIAGONAL, true);
  }
}
