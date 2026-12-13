package irvine.oeis.a332;

import irvine.math.zi.GaussianFactorization;
import irvine.math.zi.Zi;
import irvine.oeis.LambdaSequence;

/**
 * A332474 The norm of the sum of unitary divisors function (usigma) generalized for Gaussian integers.
 * @author Gregory Morse
 */
public class A332474 extends LambdaSequence {

  /** Construct the sequence. */
  public A332474() {
    super(1, n -> new GaussianFactorization(new Zi(n)).unitaryDivisorSum().abs());
  }
}
