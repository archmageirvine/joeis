package irvine.oeis.a103;

import irvine.math.zi.GaussianFactorization;
import irvine.math.zi.Zi;
import irvine.oeis.LambdaSequence;

/**
 * A103228 Real part of the sum of divisors function sigma(n) generalized for Gaussian integers.
 * @author Gregory Morse
 */
public class A103228 extends LambdaSequence {

  /** Construct the sequence. */
  public A103228() {
    super(1, n -> new GaussianFactorization(new Zi(n)).divisorSum().re());
  }
}
