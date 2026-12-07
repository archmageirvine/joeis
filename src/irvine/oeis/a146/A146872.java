package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146872 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1110-0100-0111 pattern in any orientation.
 * 1110-0100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146872 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146872() {
    super(1, "1110-0100-0111", Symmetry.HORIZONTAL);
  }
}
