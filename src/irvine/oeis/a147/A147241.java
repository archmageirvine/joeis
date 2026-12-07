package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147241 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1101-0111-0010 pattern in any orientation.
 * only in a 1101-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147241 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147241() {
    super(1, "1101-0111-0010", Symmetry.AXES);
  }
}
