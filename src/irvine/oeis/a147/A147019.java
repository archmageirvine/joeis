package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147019 Number of n X n binary arrays with all ones connected only in a 01000-11111-01000 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147019 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147019() {
    super(1, "01000-11111-01000", Symmetry.NONE);
  }
}
