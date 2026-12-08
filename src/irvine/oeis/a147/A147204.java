package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147204 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-0101-0111 pattern in any orientation.
 * 1100-0101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147204 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147204() {
    super(1, "1100-0101-0111", Symmetry.DIAGONAL, true);
  }
}
