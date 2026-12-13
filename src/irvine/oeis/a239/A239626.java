package irvine.oeis.a239;

import irvine.oeis.GaussianPrimeFactorCount;
import irvine.oeis.LambdaSequence;

/**
 * A239626 Factored over the Gaussian integers, n has a(n) prime factors counted multiply, including units -1, i, and -i.
 * @author Gregory Morse
 */
public class A239626 extends LambdaSequence {

  /** Construct the sequence. */
  public A239626() {
    super(1, n -> GaussianPrimeFactorCount.count(n, false));
  }
}
