package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146732 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1110-0111-0100 pattern in any orientation.
 * only in a 1110-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146732 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146732() {
    super(1, "1110-0111-0100", Symmetry.AXES);
  }
}
