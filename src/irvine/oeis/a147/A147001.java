package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147001 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 00100-00100-11111 pattern in any orientation.
 * 00100-00100-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147001 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147001() {
    super(1, "00100-00100-11111", Symmetry.QUARTER_TURN);
  }
}
