package irvine.oeis.a103;

import irvine.math.zi.GaussianFactorization;
import irvine.math.zi.Zi;
import irvine.oeis.LambdaSequence;

/**
 * A103222 Real part of the totient function phi(n) for Gaussian integers. See A103223 for the imaginary part and A103224 for the norm.
 * @author Gregory Morse
 */
public class A103222 extends LambdaSequence {

  /** Construct the sequence. */
  public A103222() {
    super(1, n -> new GaussianFactorization(new Zi(n)).totient().re());
  }
}
