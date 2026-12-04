package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147185 Number of n X n binary arrays with all ones connected only in a 11000-01110-00011 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147185 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147185() {
    super(1, "11000-01110-00011", Symmetry.NONE);
  }
}
