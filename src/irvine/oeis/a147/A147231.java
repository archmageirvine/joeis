package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147231 Number of n X n binary arrays with all ones connected only in a 1101-0111-0001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147231 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147231() {
    super(1, "1101-0111-0001", Symmetry.NONE);
  }
}
