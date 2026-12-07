package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147483 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 11011-01110-00100 pattern in any orientation.
 * only in a 11011-01110-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147483 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147483() {
    super(1, "11011-01110-00100", Symmetry.AXES);
  }
}
