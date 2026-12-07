package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146700 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1100-1111-0010 pattern in any orientation.
 * only in a 1100-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146700 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146700() {
    super(1, "1100-1111-0010", Symmetry.AXES);
  }
}
