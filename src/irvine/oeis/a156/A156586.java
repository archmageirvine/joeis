package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A156586 A new q-combination type general triangle sequence based on Stirling first polynomials: here q=4: m=3: t(n,k)=If[m == 0, n!, Product[Sum[(-1)^(i + k)*StirlingS1[k - 1, i]*(m + 1)^i, {i, 0, k - 1}], {k, 1, n}]]; b(n,k,m)=If[n == 0, 1, t[n, m]/(t[k, m]*t[n - k, m])].
 * @author Gregory Morse
 */
public class A156586 extends LambdaTriangle {

  // The signed Stirling sum for factor j is minus the rising factorial (q)_(j-1).
  static Z product(final int n, final int q) {
    Z prod = Z.ONE;
    Z factor = Z.ONE;
    for (int j = 1; j < n; ++j) {
      factor = factor.multiply(q + j - 1);
      prod = prod.multiply(factor);
    }
    return prod;
  }

  protected A156586(final int q) {
    super(0, (n, k) -> product(n, q).divide(product(k, q).multiply(product(n - k, q))));
  }

  /** Construct the sequence. */
  public A156586() {
    this(4);
  }
}
