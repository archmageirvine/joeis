package irvine.oeis.a220;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A220524 D-toothpick sequence of the third kind in the first quadrant.
 * @author Gregory Morse
 */
public class A220524 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A220524() {
    super(0, new A220514(), v -> v.divide(4));
  }
}
