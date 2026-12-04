package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147426 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 10101-11111 pattern in any orientation.
 * 10101-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147426 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147426() {
    super(1, "10101-11111", Symmetry.QUARTER_TURN);
  }
}
