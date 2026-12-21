package irvine.oeis.a168;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A168676 Coefficients of characteristic polynomials for a two diagonal Matrix type that has determinant equal to trace:M(n)=Table[If[ k == m &amp;&amp; m &lt; n, 1, If[k == m + 1, 1, If[k == 1 &amp;&amp; m == n, (-1)^(n + 1)*(n - 1), 0]]], {k, n}, {m, n}].
 * @author Gregory Morse
 */
public class A168676 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A168676() {
    super(0, -1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf((i == j && i < n) || i == j + 1 ? 1 : i == 1 && j == n ? ((n & 1) == 0 ? 1 - n : n - 1) : 0);
  }
}
