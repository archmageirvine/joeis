package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147217 Number of n X n binary arrays with all ones connected only in a 1100-0111-0101 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147217 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147217() {
    super(1, "1100-0111-0101", Symmetry.NONE);
  }
}
