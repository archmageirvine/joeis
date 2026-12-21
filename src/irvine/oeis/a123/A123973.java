package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A123973 Sequence of tridiagonal matrices with one center zero terminal that give a triangular sequence from the characteristic polynomials based on the 3 X 3 matrix type: {{1, -1, 0}, {-1, 1, -1}, {0, -1, 0}}.
 * @author Gregory Morse
 */
public class A123973 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A123973() {
    super(1, 0);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i == j && i < n ? 1 : Math.abs(i - j) == 1 ? -1 : 0);
  }
}
