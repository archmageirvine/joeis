package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147211 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1100-0111-0011 pattern in any orientation.
 * only in a 1100-0111-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147211 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147211() {
    super(1, "1100-0111-0011", Symmetry.AXES);
  }
}
