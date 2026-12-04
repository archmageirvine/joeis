package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147201 Number of n X n binary arrays with all ones connected only in a 1100-0101-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147201 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147201() {
    super(1, "1100-0101-0111", Symmetry.NONE);
  }
}
