package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A136451 Triangle T(n,k) with the coefficient [x^k] of the characteristic polynomial of the following n X n matrix: 2 on the main antidiagonal, -1 on the adjacent sub-antidiagonals and 0 otherwise.
 * @author Gregory Morse
 */
public class A136451 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A136451() {
    super(0, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i + j == n + 1 ? 2 : Math.abs(i + j - n - 1) == 1 ? -1 : 0);
  }
}
