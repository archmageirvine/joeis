package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147349 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 01010-11111-00100 pattern in any orientation.
 * 01010-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147349 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147349() {
    super(1, "01010-11111-00100", Symmetry.DIAGONAL, true);
  }
}
