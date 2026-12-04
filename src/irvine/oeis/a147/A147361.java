package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147361 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 01110-11111 pattern in any orientation.
 * 01110-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147361 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147361() {
    super(1, "01110-11111", Symmetry.HORIZONTAL);
  }
}
