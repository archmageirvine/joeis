package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147490 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 11101-10111 pattern in any orientation.
 * 11101-10111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147490 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147490() {
    super(1, "11101-10111", Symmetry.HORIZONTAL);
  }
}
