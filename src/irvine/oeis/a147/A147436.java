package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147436 Number of n X n binary arrays with all ones connected only in a 1010-1111-1010 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147436 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147436() {
    super(1, "1010-1111-1010", Symmetry.NONE);
  }
}
