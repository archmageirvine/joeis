package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147257 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0001-1101-0111 pattern in any orientation.
 * 0001-1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147257 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147257() {
    super(1, "0001-1101-0111", Symmetry.DIAGONAL, true);
  }
}
