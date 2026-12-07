package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146249 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 110-111-011 pattern in any orientation.
 * 110-111-011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146249 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146249() {
    super(1, "110-111-011", Symmetry.HORIZONTAL);
  }
}
