package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147219 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-0111-0101 pattern in any orientation.
 * 1100-0111-0101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147219 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147219() {
    super(1, "1100-0111-0101", Symmetry.DIAGONAL, true);
  }
}
