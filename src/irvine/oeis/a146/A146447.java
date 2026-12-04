package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146447 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1100-0110-0011 pattern in any orientation.
 * only in a 1100-0110-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146447 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146447() {
    super(1, "1100-0110-0011", Symmetry.AXES);
  }
}
