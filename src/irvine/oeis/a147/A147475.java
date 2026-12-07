package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147475 Number of n X n binary arrays with all ones connected only in a 1100-1111-1100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147475 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147475() {
    super(1, "1100-1111-1100", Symmetry.NONE);
  }
}
