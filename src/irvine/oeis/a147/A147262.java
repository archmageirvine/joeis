package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147262 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 0100-1100-0111-0001 pattern in any orientation.
 * 0100-1100-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147262 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147262() {
    super(1, "0100-1100-0111-0001", Symmetry.HORIZONTAL);
  }
}
