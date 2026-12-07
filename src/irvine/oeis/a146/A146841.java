package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146841 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1001-1111-1000 pattern in any orientation.
 * only in a 1001-1111-1000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146841 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146841() {
    super(1, "1001-1111-1000", Symmetry.AXES);
  }
}
