package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147212 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-0111-0011 pattern in any orientation.
 * 1100-0111-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147212 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147212() {
    super(1, "1100-0111-0011", Symmetry.DIAGONAL, true);
  }
}
