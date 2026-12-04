package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146857 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1101-0111-0100 pattern in any orientation.
 * only in a 1101-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146857 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146857() {
    super(1, "1101-0111-0100", Symmetry.AXES);
  }
}
