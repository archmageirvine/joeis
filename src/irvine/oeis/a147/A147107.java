package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147107 Number of n X n binary arrays with all ones connected only in a 1000-1000-1111-0010 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147107 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147107() {
    super(1, "1000-1000-1111-0010", Symmetry.NONE);
  }
}
