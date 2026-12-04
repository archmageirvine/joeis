package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147439 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1010-1111-1010 pattern in any orientation.
 * 1010-1111-1010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147439 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147439() {
    super(1, "1010-1111-1010", Symmetry.DIAGONAL);
  }
}
