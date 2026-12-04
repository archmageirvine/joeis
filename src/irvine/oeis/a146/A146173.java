package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146173 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 110-100-111 pattern in any orientation.
 * only in a 110-100-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146173 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146173() {
    super(1, "110-100-111", Symmetry.AXES);
  }
}
