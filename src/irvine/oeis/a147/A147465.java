package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147465 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1100-1111-0011 pattern in any orientation.
 * 1100-1111-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147465 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147465() {
    super(1, "1100-1111-0011", Symmetry.QUARTER_TURN);
  }
}
