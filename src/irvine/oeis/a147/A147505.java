package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147505 Number of n X n binary arrays with all ones connected only in a 11110-01111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147505 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147505() {
    super(1, "11110-01111", Symmetry.NONE);
  }
}
