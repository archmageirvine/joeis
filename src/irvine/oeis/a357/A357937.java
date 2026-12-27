package irvine.oeis.a357;

import irvine.oeis.a144.A144262;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A357937 a(n) is the least multiple of n that is not a Niven (or Harshad) number.
 * @author Gregory Morse
 */
public class A357937 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A357937() {
    super(1, new A144262(), (n, k) -> k.multiply(n));
  }
}
