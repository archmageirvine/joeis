package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147232 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1101-0111-0001 pattern in any orientation.
 * 1101-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147232 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147232() {
    super(1, "1101-0111-0001", Symmetry.HORIZONTAL);
  }
}
