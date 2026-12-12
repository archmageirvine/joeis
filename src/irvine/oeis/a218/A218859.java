package irvine.oeis.a218;

import irvine.oeis.GaussianTaxicab;
import irvine.oeis.LambdaSequence;

/**
 * A218859 A218858/4.
 * @author Gregory Morse
 */
public class A218859 extends LambdaSequence {

  /** Construct the sequence. */
  public A218859() {
    this(new GaussianTaxicab());
  }

  private A218859(final GaussianTaxicab primes) {
    super(0, n -> primes.count(n));
  }
}
