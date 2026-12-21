package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A124022 Triangular sequence from the characteristic polynomials of the SL(n,Z)/ determinants {1,-1} type triantidiagonal 2 center with one upper, -1 side antidiagonal above and below: M(3)={{0, -1, 1}, {-1, 2, -1}, {2, -1, 0}}.
 * @author Gregory Morse
 */
public class A124022 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A124022() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i + j == n + 1 ? (i == 1 ? 1 : 2) : Math.abs(i + j - n - 1) == 1 ? -1 : 0);
  }
}
