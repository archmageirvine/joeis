package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147353 Number of n X n binary arrays with all ones connected only in a 0110-0110-1111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147353 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147353() {
    super(1, "0110-0110-1111", Symmetry.NONE);
  }
}
