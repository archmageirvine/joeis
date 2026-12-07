package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147051 Number of n X n binary arrays with all ones connected only in a 0100-1101-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147051 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147051() {
    super(1, "0100-1101-0111", Symmetry.NONE);
  }
}
