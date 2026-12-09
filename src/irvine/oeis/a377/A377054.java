package irvine.oeis.a377;

import irvine.oeis.a000.A000961;
import irvine.oeis.transform.BinomialTransform;

/**
 * A377054 First term of the n-th differences of the powers of primes. Inverse zero-based binomial transform of A000961.
 * A000961.
 * @author Gregory Morse
 */
public class A377054 extends BinomialTransform {

  /** Construct the sequence. */
  public A377054() {
    super(0, new A000961(), 0, true);
  }
}
