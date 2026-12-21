package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A136450 Matrix based on counter variant Hankel matrix: (smaller at central antidiagonal) h(i,j) = If[i + j - 1 &gt; n, 0, n + 1 - (i + j - 1) Characteristic polynomials as a triangle of coefficients.
 * @author Gregory Morse
 */
public class A136450 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A136450() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(Math.max(0, n + 2 - i - j));
  }
}
