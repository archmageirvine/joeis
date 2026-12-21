package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A136705 Triangle read by rows where the n-th row gives the coefficients of the characteristic polynomial for a Fibonacci-type matrix with a=1 and b=1.
 * @author Gregory Morse
 */
public class A136705 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A136705() {
    super(0, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf((j == n && (i == 1 || i == n)) || i == j + 1 ? 1 : 0);
  }
}
