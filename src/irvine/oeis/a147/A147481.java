package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147481 Number of n X n binary arrays with all ones connected only in a 11011-01110-00100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147481 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147481() {
    super(1, "11011-01110-00100", Symmetry.NONE);
  }
}
