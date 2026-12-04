package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147346 Number of n X n binary arrays with all ones connected only in a 01010-11111-00100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147346 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147346() {
    super(1, "01010-11111-00100", Symmetry.NONE);
  }
}
