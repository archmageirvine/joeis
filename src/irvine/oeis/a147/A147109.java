package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147109 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1000-1000-1111-0010 pattern in any orientation.
 * only in a 1000-1000-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147109 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147109() {
    super(1, "1000-1000-1111-0010", Symmetry.AXES);
  }
}
