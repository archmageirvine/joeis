package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147338 Number of n X n binary arrays with all ones connected only in a 0100-0100-1111-0010-0010 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147338 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147338() {
    super(1, "0100-0100-1111-0010-0010", Symmetry.NONE);
  }
}
