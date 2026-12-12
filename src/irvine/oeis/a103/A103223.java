package irvine.oeis.a103;

import irvine.math.zi.GaussianFactorization;
import irvine.math.zi.Zi;
import irvine.oeis.LambdaSequence;

/**
 * A103223 Imaginary part of the totient function phi(n) for Gaussian integers. See A103222 for the real part and A103224 for the norm.
 * @author Gregory Morse
 */
public class A103223 extends LambdaSequence {

  /** Construct the sequence. */
  public A103223() {
    super(1, n -> new GaussianFactorization(new Zi(n)).totient().im());
  }
}
