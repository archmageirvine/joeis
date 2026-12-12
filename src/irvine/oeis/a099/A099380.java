package irvine.oeis.a099;

import irvine.math.zi.GaussianFactorization;
import irvine.math.zi.Zi;
import irvine.oeis.LambdaSequence;

/**
 * A099380 The imaginary part of -n', the arithmetic derivative for Gaussian integers.
 * @author Gregory Morse
 */
public class A099380 extends LambdaSequence {

  /** Construct the sequence. */
  public A099380() {
    super(n -> GaussianFactorization.derivative(new Zi(n)).im().negate());
  }
}
