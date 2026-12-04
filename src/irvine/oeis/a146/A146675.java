package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146675 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1100-0111-1100 pattern in any orientation.
 * 1100-0111-1100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146675 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146675() {
    super(1, "1100-0111-1100", Symmetry.HORIZONTAL);
  }
}
