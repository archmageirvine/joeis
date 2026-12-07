package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147162 Number of n X n binary arrays with all ones connected only in a 1000-1101-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147162 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147162() {
    super(1, "1000-1101-0111", Symmetry.NONE);
  }
}
