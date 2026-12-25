package irvine.oeis.a366;

import irvine.oeis.transform.BernoulliDerivativeDenominators;

/**
 * A366189 a(n) is the positive integer k such that the k-th derivative of the n-th Bernoulli polynomial B(n, x) contains only integer coefficients but no lower derivative of B(n, x) has this property.
 * @author Gregory Morse
 */
public class A366189 extends BernoulliDerivativeDenominators {
  /** Construct the sequence. */
  public A366189() {
    super(1, 1, 0);
  }
}
