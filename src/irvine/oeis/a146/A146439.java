package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146439 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1100-0100-0111 pattern in any orientation.
 * only in a 1100-0100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146439 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146439() {
    super(1, "1100-0100-0111", Symmetry.AXES);
  }
}
