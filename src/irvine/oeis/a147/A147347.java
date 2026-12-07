package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147347 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 01010-11111-00100 pattern in any orientation.
 * 01010-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147347 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147347() {
    super(1, "01010-11111-00100", Symmetry.HORIZONTAL);
  }
}
