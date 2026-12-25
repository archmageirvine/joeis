package irvine.oeis.a138;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A138774 Triangle read by rows: T(n,k) is the number of partitions of k that fit into a 2n by n box (n&gt;=0; 0&lt;=k&lt;=2n^2).
 * @author Gregory Morse
 */
public class A138774 extends FinitePolynomialRows {

  private static Polynomial<Z> gaussian(final int n, final int k) {
    return Polynomial.create(GaussianBinomialPolynomials.polynomial(n, k, Integer.MAX_VALUE));
  }

  /** Construct the sequence. */
  public A138774() {
    super(0, 0, n -> gaussian(3 * n, n));
  }
}
