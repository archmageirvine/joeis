package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147076 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 10000-11111-10000 pattern in any orientation.
 * 10000-11111-10000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147076 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147076() {
    super(1, "10000-11111-10000", Symmetry.HORIZONTAL);
  }
}
