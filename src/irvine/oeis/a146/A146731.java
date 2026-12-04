package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146731 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1110-0111-0100 pattern in any orientation.
 * 1110-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146731 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146731() {
    super(1, "1110-0111-0100", Symmetry.HORIZONTAL);
  }
}
