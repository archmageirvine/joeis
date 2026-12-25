package irvine.oeis.a366;

import irvine.oeis.transform.BernoulliDerivativeDenominators;

/**
 * A366168 Denominator of the second derivative of the n-th Bernoulli polynomial B(n,x).
 * @author Gregory Morse
 */
public class A366168 extends BernoulliDerivativeDenominators {
  /** Construct the sequence. */
  public A366168() {
    super(1, 1, 2);
  }
}
