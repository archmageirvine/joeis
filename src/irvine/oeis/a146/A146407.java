package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146407 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1000-1111-0100 pattern in any orientation.
 * only in a 1000-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146407 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146407() {
    super(1, "1000-1111-0100", Symmetry.AXES);
  }
}
