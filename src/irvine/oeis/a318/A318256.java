package irvine.oeis.a318;

import irvine.oeis.transform.BernoulliDerivativeDenominators;

/**
 * A318256 a(n) = (denominator of B(n,x)) / (the squarefree kernel of n+1), where B(n,x) is the n-th Bernoulli polynomial.
 * @author Gregory Morse
 */
public class A318256 extends BernoulliDerivativeDenominators {
  /** Construct the sequence. */
  public A318256() {
    super(0, 1, 1);
  }
}
