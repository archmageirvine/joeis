package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A136481 Triangle: h(n,m)=If[m == 1, n, If[n - m + 1 == 0, 1, If[n - m == 0, 1, If[n - m &gt; 0, 1, 0]]]],n,m&lt;=d.
 * @author Gregory Morse
 */
public class A136481 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A136481() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(j == 1 ? i : j <= i + 1 ? 1 : 0);
  }
}
