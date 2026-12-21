package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A176427 A symmetrical triangle sequence:q=2;c(n,q)=Product[1 - q^i, {i, 1, n}];t(n,m,q)=-Eulerian[n + 1, m] + 2*c(n, q)/(c(m, q)*c(n - m, q)).
 * @author Gregory Morse
 */
public class A176427 extends LambdaTriangle {

  /**
   * Construct the triangle.
   * @param q base of the Gaussian binomial
   */
  protected A176427(final int q) {
    super(0, (n, k) -> Binomial.gaussianBinomial(n, k, q).multiply2().subtract(Functions.EULERIAN1.z(n + 1, k)));
  }

  /** Construct the sequence. */
  public A176427() {
    this(2);
  }
}
