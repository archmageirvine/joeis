package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147075 Number of n X n binary arrays with all ones connected only in a 10000-11111-10000 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147075 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147075() {
    super(1, "10000-11111-10000", Symmetry.NONE);
  }
}
