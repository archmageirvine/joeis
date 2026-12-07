package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147011 Number of n X n binary arrays with all ones connected only in a 01000-11111-00010 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147011 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147011() {
    super(1, "01000-11111-00010", Symmetry.NONE);
  }
}
