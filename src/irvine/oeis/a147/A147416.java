package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147416 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1001-1111-0110 pattern in any orientation.
 * 1001-1111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147416 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147416() {
    super(1, "1001-1111-0110", Symmetry.DIAGONAL);
  }
}
