package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147413 Number of n X n binary arrays with all ones connected only in a 1001-1111-0110 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147413 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147413() {
    super(1, "1001-1111-0110", Symmetry.NONE);
  }
}
