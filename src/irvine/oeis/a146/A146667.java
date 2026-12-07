package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146667 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1100-0111-0110 pattern in any orientation.
 * 1100-0111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146667 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146667() {
    super(1, "1100-0111-0110", Symmetry.HORIZONTAL);
  }
}
