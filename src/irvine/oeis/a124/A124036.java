package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A124036 Alternating ones and twos tridiagonal matrices ( columns of 1's and twos) to give a triangular sequence: m(n,m,d)=If[ n == m, 1 + (1 - (-1)^(n + 1))/2, If[n == m - 1 || n == m + 1, 1 + (1 - (-1)^n)/2, 0]].
 * @author Gregory Morse
 */
public class A124036 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A124036() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i == j ? 1 + (i - 1) % 2 : Math.abs(i - j) == 1 ? 1 + i % 2 : 0);
  }
}
