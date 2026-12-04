package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147469 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1100-1111-0100-0100 pattern in any orientation.
 * only in a 1100-1111-0100-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147469 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147469() {
    super(1, "1100-1111-0100-0100", Symmetry.AXES);
  }
}
