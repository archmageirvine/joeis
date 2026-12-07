package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147261 Number of n X n binary arrays with all ones connected only in a 0100-1100-0111-0001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147261 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147261() {
    super(1, "0100-1100-0111-0001", Symmetry.NONE);
  }
}
