package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147460 Number of n X n binary arrays with all ones connected only in a 1100-1111-0011 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147460 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147460() {
    super(1, "1100-1111-0011", Symmetry.NONE);
  }
}
