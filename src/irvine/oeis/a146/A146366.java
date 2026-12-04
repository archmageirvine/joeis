package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146366 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 0100-1111-0010 pattern in any orientation.
 * 0100-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146366 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146366() {
    super(1, "0100-1111-0010", Symmetry.HORIZONTAL);
  }
}
