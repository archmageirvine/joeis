package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147234 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1101-0111-0001 pattern in any orientation.
 * 1101-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147234 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147234() {
    super(1, "1101-0111-0001", Symmetry.DIAGONAL, true);
  }
}
