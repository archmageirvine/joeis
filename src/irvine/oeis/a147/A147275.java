package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147275 Number of n X n binary arrays with all ones connected only in a 1000-1100-0111-0001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147275 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147275() {
    super(1, "1000-1100-0111-0001", Symmetry.NONE);
  }
}
