package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147131 Number of n X n binary arrays with all ones connected only in a 1000-1001-1111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147131 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147131() {
    super(1, "1000-1001-1111", Symmetry.NONE);
  }
}
