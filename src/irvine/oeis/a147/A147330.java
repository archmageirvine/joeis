package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147330 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 00100-00100-11111-00100 pattern in any orientation.
 * 00100-00100-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147330 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147330() {
    super(1, "00100-00100-11111-00100", Symmetry.QUARTER_TURN);
  }
}
