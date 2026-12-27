package irvine.oeis.a357;

import irvine.oeis.a144.A144261;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A357936 a(n) is the least multiple of n that is a Niven (or Harshad) number.
 * @author Gregory Morse
 */
public class A357936 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A357936() {
    super(1, new A144261(), (n, k) -> k.multiply(n));
  }
}
