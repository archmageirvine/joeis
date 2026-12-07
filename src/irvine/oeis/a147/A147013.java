package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147013 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 01000-11111-00010 pattern in any orientation.
 * only in a 01000-11111-00010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147013 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147013() {
    super(1, "01000-11111-00010", Symmetry.AXES);
  }
}
