package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147264 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0100-1100-0111-0001 pattern in any orientation.
 * 0100-1100-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147264 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147264() {
    super(1, "0100-1100-0111-0001", Symmetry.DIAGONAL, true);
  }
}
