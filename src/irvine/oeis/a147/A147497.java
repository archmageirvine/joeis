package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147497 Number of n X n binary arrays with all ones connected only in a 1110-0110-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147497 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147497() {
    super(1, "1110-0110-0111", Symmetry.NONE);
  }
}
