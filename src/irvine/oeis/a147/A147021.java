package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147021 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 01000-11111-01000 pattern in any orientation.
 * only in a 01000-11111-01000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147021 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147021() {
    super(1, "01000-11111-01000", Symmetry.AXES);
  }
}
