package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147202 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1100-0101-0111 pattern in any orientation.
 * 1100-0101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147202 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147202() {
    super(1, "1100-0101-0111", Symmetry.HORIZONTAL);
  }
}
