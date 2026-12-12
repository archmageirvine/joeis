package irvine.oeis.a225;

import irvine.oeis.GaussianTaxicab;
import irvine.oeis.LambdaSequence;

/**
 * A225071 Number of Gaussian primes at taxicab distance 2n-1 from the origin.
 * @author Gregory Morse
 */
public class A225071 extends LambdaSequence {

  /** Construct the sequence. */
  public A225071() {
    this(new GaussianTaxicab());
  }

  private A225071(final GaussianTaxicab primes) {
    super(1, n -> primes.count(2 * n - 1).multiply(4));
  }
}
