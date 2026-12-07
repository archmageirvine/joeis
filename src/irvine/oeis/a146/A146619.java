package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146619 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1001-1111 pattern in any orientation.
 * 1001-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146619 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146619() {
    super(1, "1001-1111", Symmetry.HORIZONTAL);
  }
}
