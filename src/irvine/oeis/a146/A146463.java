package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146463 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1100-0111-0100 pattern in any orientation.
 * only in a 1100-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146463 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146463() {
    super(1, "1100-0111-0100", Symmetry.AXES);
  }
}
