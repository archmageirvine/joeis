package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146031 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 3X3 el 1,1 1,2 1,3 2,3 3,3 in any orientation.
 * el 1,1 1,2 1,3 2,3 3,3 in any orientation.
 * @author Gregory Morse
 */
public class A146031 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146031() {
    super(1, "111-001-001", Symmetry.HORIZONTAL);
  }
}
