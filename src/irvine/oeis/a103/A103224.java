package irvine.oeis.a103;

import irvine.math.zi.GaussianFactorization;
import irvine.math.zi.Zi;
import irvine.oeis.LambdaSequence;

/**
 * A103224 Norm of the totient function phi(n) for Gaussian integers. See A103222 and A103223 for the real and imaginary parts.
 * @author Gregory Morse
 */
public class A103224 extends LambdaSequence {

  /** Construct the sequence. */
  public A103224() {
    super(1, n -> new GaussianFactorization(new Zi(n)).totient().abs());
  }
}
