package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147006 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 00100-11111-00100 pattern in any orientation.
 * 00100-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147006 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147006() {
    super(1, "00100-11111-00100", Symmetry.DIAGONAL, true);
  }
}
