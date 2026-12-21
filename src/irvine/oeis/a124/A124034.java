package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A124034 Tri-antidiagonal matrices of central ones with upper negative one to give a triangular sequence: first element is negative one. k=1;m(n,m,d)=If[n + m - 1 == d &amp;&amp; n &gt; 1, k, If[n + m ==d, -1, If[n + m - 2 == d, -1, If[n == 1 &amp;&amp; m == d, -k, 0]]]].
 * @author Gregory Morse
 */
public class A124034 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A124034() {
    super(1, -1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i + j == n + 1 ? (i == 1 ? -1 : 1) : Math.abs(i + j - n - 1) == 1 ? -1 : 0);
  }
}
