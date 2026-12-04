package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146817 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1000-1110-0111 pattern in any orientation.
 * only in a 1000-1110-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146817 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146817() {
    super(1, "1000-1110-0111", Symmetry.AXES);
  }
}
