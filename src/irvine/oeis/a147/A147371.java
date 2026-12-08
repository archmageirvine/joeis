package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147371 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0111-1100-0111 pattern in any orientation.
 * 0111-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147371 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147371() {
    super(1, "0111-1100-0111", Symmetry.DIAGONAL, true);
  }
}
