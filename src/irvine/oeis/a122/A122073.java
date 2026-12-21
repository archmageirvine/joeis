package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A122073 Triangular array from Steinbach matrices plus their squares as characteristic polynomials: M[i,j]=A[i,j]+A[i,j]^2: A[i,j]^2=Min[i,j]; CharacteristicPolynomial[M[i,j]];.
 * @author Gregory Morse
 */
public class A122073 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A122073() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(Math.min(i, j) + (i + j <= n + 1 ? 1 : 0));
  }
}
