package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146676 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1100-0111-1100 pattern in any orientation.
 * only in a 1100-0111-1100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146676 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146676() {
    super(1, "1100-0111-1100", Symmetry.AXES);
  }
}
