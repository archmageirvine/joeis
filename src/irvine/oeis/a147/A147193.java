package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147193 Number of n X n binary arrays with all ones connected only in a 1100-0100-0111-0001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147193 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147193() {
    super(1, "1100-0100-0111-0001", Symmetry.NONE);
  }
}
