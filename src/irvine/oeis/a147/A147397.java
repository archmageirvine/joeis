package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147397 Number of n X n binary arrays with all ones connected only in a 1000-1110-0111-0001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147397 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147397() {
    super(1, "1000-1110-0111-0001", Symmetry.NONE);
  }
}
