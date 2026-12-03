package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147059 Number of n X n binary arrays with all ones connected only in a 01010-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147059 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147059() {
    super(1, "01010-11111", Symmetry.NONE);
  }
}
