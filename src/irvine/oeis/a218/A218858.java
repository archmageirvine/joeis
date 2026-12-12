package irvine.oeis.a218;

import irvine.oeis.GaussianTaxicab;
import irvine.oeis.LambdaSequence;

/**
 * A218858 Number of Gaussian primes at taxicab distance n from the origin.
 * @author Gregory Morse
 */
public class A218858 extends LambdaSequence {

  /** Construct the sequence. */
  public A218858() {
    this(new GaussianTaxicab());
  }

  private A218858(final GaussianTaxicab primes) {
    super(0, n -> primes.count(n).multiply(4));
  }
}
