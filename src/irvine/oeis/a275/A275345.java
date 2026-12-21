package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A275345 Characteristic polynomials of a square matrix based on A051731 where A051731(1,N)=1 and A051731(N,N)=0 and where N=size of matrix, analogous to the Redheffer matrix.
 * @author Gregory Morse
 */
public class A275345 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A275345() {
    super(0, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(j == n ? (i == 1 ? 1 : 0) : i % j == 0 ? 1 : 0);
  }
}
