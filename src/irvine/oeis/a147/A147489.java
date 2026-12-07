package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147489 Number of n X n binary arrays with all ones connected only in a 11101-10111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147489 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147489() {
    super(1, "11101-10111", Symmetry.NONE);
  }
}
