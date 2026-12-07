package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147476 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1100-1111-1100 pattern in any orientation.
 * 1100-1111-1100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147476 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147476() {
    super(1, "1100-1111-1100", Symmetry.HORIZONTAL);
  }
}
