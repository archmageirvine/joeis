package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147091 Number of n X n binary arrays with all ones connected only in a 1000-1000-1000-1111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147091 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147091() {
    super(1, "1000-1000-1000-1111", Symmetry.NONE);
  }
}
