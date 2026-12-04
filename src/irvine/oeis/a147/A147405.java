package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147405 Number of n X n binary arrays with all ones connected only in a 1001-1001-1111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147405 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147405() {
    super(1, "1001-1001-1111", Symmetry.NONE);
  }
}
