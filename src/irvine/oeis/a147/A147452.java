package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147452 Number of n X n binary arrays with all ones connected only in a 11000-01111-11000 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147452 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147452() {
    super(1, "11000-01111-11000", Symmetry.NONE);
  }
}
