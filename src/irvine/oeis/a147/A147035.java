package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147035 Number of n X n binary arrays with all ones connected only in a 0100-0100-1111-0100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147035 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147035() {
    super(1, "0100-0100-1111-0100", Symmetry.NONE);
  }
}
