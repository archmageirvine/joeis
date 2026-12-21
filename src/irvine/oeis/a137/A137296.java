package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A137296 Antidiagonal triangular matrices of factorials as the example: M(3)={{0, 0, 1}, {0, 1, 2}, {1, 2, 6}}; the matrices are used to get characteristic polynomials and the triangular sequence is the coefficients of those characteristic polynomials.
 * @author Gregory Morse
 */
public class A137296 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A137296() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return i + j > n && n > 1 ? Functions.FACTORIAL.z(i + j - n) : Z.ZERO;
  }
}
