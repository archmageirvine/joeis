package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146668 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1100-0111-0110 pattern in any orientation.
 * only in a 1100-0111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146668 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146668() {
    super(1, "1100-0111-0110", Symmetry.AXES);
  }
}
