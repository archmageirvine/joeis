package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146723 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1101-0111 pattern in any orientation.
 * 1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146723 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146723() {
    super(1, "1101-0111", Symmetry.HORIZONTAL);
  }
}
