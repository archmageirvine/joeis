package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147467 Number of n X n binary arrays with all ones connected only in a 1100-1111-0100-0100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147467 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147467() {
    super(1, "1100-1111-0100-0100", Symmetry.NONE);
  }
}
