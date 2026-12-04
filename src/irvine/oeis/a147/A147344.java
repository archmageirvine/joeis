package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147344 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 0100-0100-1111-0010-0010 pattern in any orientation.
 * 0100-0100-1111-0010-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147344 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147344() {
    super(1, "0100-0100-1111-0010-0010", Symmetry.QUARTER_TURN);
  }
}
