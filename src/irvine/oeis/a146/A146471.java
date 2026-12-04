package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146471 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1110-0111 pattern in any orientation.
 * only in a 1110-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146471 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146471() {
    super(1, "1110-0111", Symmetry.AXES);
  }
}
