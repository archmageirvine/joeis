package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147067 Number of n X n binary arrays with all ones connected only in a 10000-11111-00001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147067 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147067() {
    super(1, "10000-11111-00001", Symmetry.NONE);
  }
}
