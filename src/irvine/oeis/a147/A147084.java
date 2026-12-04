package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147084 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 10001-11111 pattern in any orientation.
 * 10001-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147084 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147084() {
    super(1, "10001-11111", Symmetry.HORIZONTAL);
  }
}
