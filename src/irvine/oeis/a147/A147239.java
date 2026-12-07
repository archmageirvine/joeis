package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147239 Number of n X n binary arrays with all ones connected only in a 1101-0111-0010 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147239 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147239() {
    super(1, "1101-0111-0010", Symmetry.NONE);
  }
}
