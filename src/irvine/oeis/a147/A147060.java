package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147060 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 01010-11111 pattern in any orientation.
 * 01010-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147060 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147060() {
    super(1, "01010-11111", Symmetry.HORIZONTAL);
  }
}
