package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147368 Number of n X n binary arrays with all ones connected only in a 0111-1100-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147368 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147368() {
    super(1, "0111-1100-0111", Symmetry.NONE);
  }
}
