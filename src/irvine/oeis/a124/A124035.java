package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A124035 Tridiagonal matrices of central ones with lower negative one to give a triangular sequence: first element is negative one. m(n,m,d)=If[ n == m &amp;&amp; n &lt; d &amp;&amp; m &lt; d, 1, If[n == m - 1 || n == m + 1, -1, If[n == m == d, -1, 0]].
 * @author Gregory Morse
 */
public class A124035 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A124035() {
    super(1, -1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i == j ? (i == n ? -1 : 1) : Math.abs(i - j) == 1 ? -1 : 0);
  }
}
