package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147445 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 11000-01100-00110-00011 pattern in any orientation.
 * 11000-01100-00110-00011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147445 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147445() {
    super(1, "11000-01100-00110-00011", Symmetry.HORIZONTAL);
  }
}
