package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A331545 Triangle of constant term of the symmetric q-binomial coefficients.
 * @author Gregory Morse
 */
public class A331545 extends LambdaTriangle {

  /** Construct the sequence. */
  public A331545() {
    this(new GaussianBinomialPolynomials());
  }

  private A331545(final GaussianBinomialPolynomials model) {
    super(0, (n, k) -> {
      final int degree = Math.multiplyExact(k, n - k);
      return (degree & 1) == 0 ? model.slice(n, k, degree / 2) : Z.ZERO;
    });
  }
}
