package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147283 Number of n X n binary arrays with all ones connected only in a 1100-0111-0001-0001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147283 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147283() {
    super(1, "1100-0111-0001-0001", Symmetry.NONE);
  }
}
