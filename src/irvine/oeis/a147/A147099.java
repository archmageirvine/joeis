package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147099 Number of n X n binary arrays with all ones connected only in a 1000-1000-1100-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147099 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147099() {
    super(1, "1000-1000-1100-0111", Symmetry.NONE);
  }
}
