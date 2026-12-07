package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146911 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 0100-1110-0111-0010 pattern in any orientation.
 * only in a 0100-1110-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146911 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146911() {
    super(1, "0100-1110-0111-0010", Symmetry.AXES);
  }
}
