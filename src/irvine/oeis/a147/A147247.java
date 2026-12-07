package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147247 Number of n X n binary arrays with all ones connected only in a 11100-00100-00111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147247 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147247() {
    super(1, "11100-00100-00111", Symmetry.NONE);
  }
}
