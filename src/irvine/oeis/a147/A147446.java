package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147446 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 11000-01100-00110-00011 pattern in any orientation.
 * only in a 11000-01100-00110-00011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147446 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147446() {
    super(1, "11000-01100-00110-00011", Symmetry.AXES);
  }
}
