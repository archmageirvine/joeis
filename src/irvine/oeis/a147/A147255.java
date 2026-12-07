package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147255 Number of n X n binary arrays with all ones connected only in a 0001-1101-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147255 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147255() {
    super(1, "0001-1101-0111", Symmetry.NONE);
  }
}
