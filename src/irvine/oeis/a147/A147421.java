package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147421 Number of n X n binary arrays with all ones connected only in a 10101-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147421 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147421() {
    super(1, "10101-11111", Symmetry.NONE);
  }
}
