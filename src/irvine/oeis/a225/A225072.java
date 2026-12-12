package irvine.oeis.a225;

import irvine.oeis.GaussianTaxicab;
import irvine.oeis.LambdaSequence;

/**
 * A225072 Number of first-quadrant Gaussian primes at taxicab distance 2n-1 from the origin.
 * @author Gregory Morse
 */
public class A225072 extends LambdaSequence {

  /** Construct the sequence. */
  public A225072() {
    this(new GaussianTaxicab());
  }

  private A225072(final GaussianTaxicab primes) {
    super(1, n -> primes.count(2 * n - 1));
  }
}
