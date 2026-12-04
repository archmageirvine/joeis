package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147454 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 11000-01111-11000 pattern in any orientation.
 * only in a 11000-01111-11000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147454 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147454() {
    super(1, "11000-01111-11000", Symmetry.AXES);
  }
}
