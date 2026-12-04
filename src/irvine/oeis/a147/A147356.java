package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147356 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0110-0110-1111 pattern in any orientation.
 * 0110-0110-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147356 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147356() {
    super(1, "0110-0110-1111", Symmetry.DIAGONAL);
  }
}
