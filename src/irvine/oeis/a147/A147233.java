package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147233 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1101-0111-0001 pattern in any orientation.
 * only in a 1101-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147233 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147233() {
    super(1, "1101-0111-0001", Symmetry.AXES);
  }
}
