package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146997 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 00100-00100-11111 pattern in any orientation.
 * only in a 00100-00100-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146997 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146997() {
    super(1, "00100-00100-11111", Symmetry.AXES);
  }
}
