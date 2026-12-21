package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A123343 Polygon cycle matrices as their characteristic polynomials to form a triangular array.
 * @author Gregory Morse
 */
public class A123343 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A123343() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(Math.abs(i - j) == 1 || Math.abs(i - j) == n - 1 ? 1 : 0);
  }
}
