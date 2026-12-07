package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147178 Number of n X n binary arrays with all ones connected only in a 1000-1111-0101 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147178 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147178() {
    super(1, "1000-1111-0101", Symmetry.NONE);
  }
}
