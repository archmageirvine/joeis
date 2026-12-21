package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A136678 Triangle read by rows: n-th row (n&gt;=0) gives coefficients of characteristic polynomial of n X n generalized Cartan matrix M defined in Comments.
 * @author Gregory Morse
 */
public class A136678 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A136678() {
    super(0, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i == j ? 2 : i == n / 2 + 1 && j == n / 2 ? -2 : Math.abs(i - j) == 1 ? -1 : 0);
  }
}
