package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146604 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1000-1111-0001 pattern in any orientation.
 * only in a 1000-1111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146604 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146604() {
    super(1, "1000-1111-0001", Symmetry.AXES);
  }
}
