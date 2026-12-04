package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147390 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 10001-11111-00100 pattern in any orientation.
 * 10001-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147390 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147390() {
    super(1, "10001-11111-00100", Symmetry.QUARTER_TURN);
  }
}
