package irvine.oeis.a157;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A157320 Symmetrical Hahn weights on q-form factorials:m=1;q=2; q-form:t(n,m)=If[m == 0, n!, Product[Sum[(m + 1)^i, {i, 0, k - 1}], {k, 1, n}]]; Hahn weight:b(n,k,m)=If[n == 0, 1, (n!*t[m + 1, k]*t[m + 1, n - k])/(k!*(n - k)!*t[1, n])].
 * @author Gregory Morse
 */
public class A157320 extends LambdaTriangle {

  private static Z factorial(final int n, final int k) {
    Z product = Z.ONE;
    Z term = Z.ONE;
    for (int j = 2; j <= n; ++j) {
      term = term.multiply(k + 1L).add(1);
      product = product.multiply(term);
    }
    return product;
  }

  protected A157320(final int m) {
    super(0, (n, k) -> n == 0 ? Z.ONE : Binomial.binomial(n, k).multiply(factorial(m + 1, k)).multiply(factorial(m + 1, n - k)));
  }

  /** Construct the sequence. */
  public A157320() {
    this(1);
  }
}
