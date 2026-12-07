package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146660 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1100-0111-0001 pattern in any orientation.
 * only in a 1100-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146660 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146660() {
    super(1, "1100-0111-0001", Symmetry.AXES);
  }
}
