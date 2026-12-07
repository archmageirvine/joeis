package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147223 Number of n X n binary arrays with all ones connected only in a 11011-01110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147223 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147223() {
    super(1, "11011-01110", Symmetry.NONE);
  }
}
