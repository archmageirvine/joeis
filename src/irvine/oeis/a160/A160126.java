package irvine.oeis.a160;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A160126 Total number of squares and rectangles in the toothpick structure after n stages, divided by 2. (See A139250).
 * A139250).
 * @author Gregory Morse
 */
public class A160126 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A160126() {
    super(new A160124(), v -> v.divide2());
  }
}
