package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145858 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in two by two blocks.
 * by two blocks.
 * @author Gregory Morse
 */
public class A145858 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145858() {
    super(1, "11-11", Symmetry.HORIZONTAL);
  }
}
