package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146628 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1010-1111-0010 pattern in any orientation.
 * only in a 1010-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146628 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146628() {
    super(1, "1010-1111-0010", Symmetry.AXES);
  }
}
