package irvine.oeis.a249;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A249760 Numbers k such that k+1 and sigma(k) are both primes.
 * @author Gregory Morse
 */
public class A249760 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A249760() {
    super(1, new A249759(), v -> v.subtract(1));
  }
}
