package irvine.oeis.a160;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A160167 Total number of single toothpicks after n-th stage in the Y-toothpick structure of A160120.
 * @author Gregory Morse
 */
public class A160167 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A160167() {
    super(new A160120(), v -> v.multiply(3));
  }
}
