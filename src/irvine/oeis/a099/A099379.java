package irvine.oeis.a099;

import irvine.math.zi.GaussianFactorization;
import irvine.math.zi.Zi;
import irvine.oeis.LambdaSequence;

/**
 * A099379 The real part of n', the arithmetic derivative for Gaussian integers.
 * @author Gregory Morse
 */
public class A099379 extends LambdaSequence {

  /** Construct the sequence. */
  public A099379() {
    super(n -> GaussianFactorization.derivative(new Zi(n)).re());
  }
}
