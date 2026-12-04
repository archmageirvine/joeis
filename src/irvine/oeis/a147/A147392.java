package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147392 Number of n X n binary arrays with all ones connected only in a 1000-1000-1111-0001-0001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147392 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147392() {
    super(1, "1000-1000-1111-0001-0001", Symmetry.NONE);
  }
}
