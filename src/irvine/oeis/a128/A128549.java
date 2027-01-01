package irvine.oeis.a128;

import irvine.oeis.a000.A000217;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A128549 Difference between triangular number and next perfect square.
 * @author Gregory Morse
 */
public class A128549 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A128549() {
    super(1, new A000217().skip(1), t -> t.sqrt().add(1).square().subtract(t));
  }
}
