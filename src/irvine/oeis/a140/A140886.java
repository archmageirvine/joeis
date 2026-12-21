package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A140886 Triangle read by rows: coefficients of the characteristic polynomials of Redheffer matrices.
 * @author Gregory Morse
 */
public class A140886 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A140886() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(j == 1 || j % i == 0 ? 1 : 0);
  }
}
