package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147500 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1110-0110-0111 pattern in any orientation.
 * 1110-0110-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147500 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147500() {
    super(1, "1110-0110-0111", Symmetry.DIAGONAL);
  }
}
