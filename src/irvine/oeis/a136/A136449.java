package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A136449 Expansions of the characteristic polynomials of certain matrices, see Mathematica code.
 * @author Gregory Morse
 */
public class A136449 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A136449() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i + j <= n + 1 ? i + j - 1 : 0);
  }
}
