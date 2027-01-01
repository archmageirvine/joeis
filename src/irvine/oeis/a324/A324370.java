package irvine.oeis.a324;

import irvine.oeis.transform.BernoulliDerivativeDenominators;

/**
 * A324370 Product of all primes p not dividing n such that the sum of the base-p digits of n is at least p, or 1 if no such prime exists.
 * @author Gregory Morse
 */
public class A324370 extends BernoulliDerivativeDenominators {

  /** Construct the sequence. */
  public A324370() {
    super(1, 1, 1);
  }
}
