package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147083 Number of n X n binary arrays with all ones connected only in a 10001-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147083 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147083() {
    super(1, "10001-11111", Symmetry.NONE);
  }
}
