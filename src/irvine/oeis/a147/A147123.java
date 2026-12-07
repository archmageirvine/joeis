package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147123 Number of n X n binary arrays with all ones connected only in a 1000-1000-1111-1000 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147123 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147123() {
    super(1, "1000-1000-1111-1000", Symmetry.NONE);
  }
}
