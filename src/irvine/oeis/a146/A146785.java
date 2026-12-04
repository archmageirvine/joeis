package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146785 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 0100-1100-1111 pattern in any orientation.
 * only in a 0100-1100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146785 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146785() {
    super(1, "0100-1100-1111", Symmetry.AXES);
  }
}
