package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A124021 All ones and negatives ones tri-antidiagonal matrices like as characteristic polynomial triangular sequence: M(3)={{0, -1, 1}, {-1, 1, -1}, {1, -1, 0}}.
 * @author Gregory Morse
 */
public class A124021 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A124021() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i + j == n + 1 ? 1 : Math.abs(i + j - n - 1) == 1 ? -1 : 0);
  }
}
