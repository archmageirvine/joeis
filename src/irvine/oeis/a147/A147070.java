package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147070 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 10000-11111-00001 pattern in any orientation.
 * 10000-11111-00001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147070 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147070() {
    super(1, "10000-11111-00001", Symmetry.DIAGONAL, true);
  }
}
