package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147428 Number of n X n binary arrays with all ones connected only in a 1010-1111-0101 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147428 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147428() {
    super(1, "1010-1111-0101", Symmetry.NONE);
  }
}
