package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A136458 Triangle of coefficients of the characteristic polynomial of a bi-orthogonal n X n matrix: h(i,j) = If[i - j == 0, 1, If[Abs[i - j] - n/2 == 0, -1, 0]];i,j&lt;=n; example n=4: {{1, 0, -1, 0}, {0, 1, 0, -1}, {-1, 0, 1, 0}, {0, -1, 0, 1}}.
 * @author Gregory Morse
 */
public class A136458 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A136458() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i == j ? 1 : 2 * Math.abs(i - j) == n ? -1 : 0);
  }
}
