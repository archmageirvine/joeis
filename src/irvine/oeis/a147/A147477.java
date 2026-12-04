package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147477 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-1111-1100 pattern in any orientation.
 * 1100-1111-1100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147477 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147477() {
    super(1, "1100-1111-1100", Symmetry.DIAGONAL);
  }
}
