package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147325 Number of n X n binary arrays with all ones connected only in a 00100-00100-11111-00100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147325 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147325() {
    super(1, "00100-00100-11111-00100", Symmetry.NONE);
  }
}
