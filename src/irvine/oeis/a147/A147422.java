package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147422 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 10101-11111 pattern in any orientation.
 * 10101-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147422 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147422() {
    super(1, "10101-11111", Symmetry.HORIZONTAL);
  }
}
