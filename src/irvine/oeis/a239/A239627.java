package irvine.oeis.a239;

import irvine.oeis.GaussianPrimeFactorCount;
import irvine.oeis.LambdaSequence;

/**
 * A239627 Factored over the Gaussian integers, n has a(n) distinct prime factors, including units -1, i, and -i.
 * @author Gregory Morse
 */
public class A239627 extends LambdaSequence {

  /** Construct the sequence. */
  public A239627() {
    super(1, n -> GaussianPrimeFactorCount.count(n, true));
  }
}
