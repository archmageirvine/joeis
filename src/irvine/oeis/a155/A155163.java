package irvine.oeis.a155;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A155163 Triangle T(n,k): the coefficient of [x^k] of the series -(x-1)^(2*n+1) *Sum_{j&gt;=0} (j+1)^n *binomial(j,n) * x^(j-n); columns 0&lt;=k&lt;n.
 * @author Gregory Morse
 */
public class A155163 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A155163() {
    super(1, 1, n -> numerator(2 * n, j -> Z.valueOf((long) j + n + 1).pow(n).multiply(Binomial.binomial((long) j + n, n))));
  }
}
