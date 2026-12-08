package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147196 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-0100-0111-0001 pattern in any orientation.
 * 1100-0100-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147196 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147196() {
    super(1, "1100-0100-0111-0001", Symmetry.DIAGONAL, true);
  }
}
