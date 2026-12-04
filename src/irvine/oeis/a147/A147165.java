package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147165 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1000-1101-0111 pattern in any orientation.
 * 1000-1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147165 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147165() {
    super(1, "1000-1101-0111", Symmetry.DIAGONAL);
  }
}
