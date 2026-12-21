package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A123735 zero centered pentadiagonal matrices as a triangular sequence of Characteristic polynomials: Matrix model: M4={{0, -1, -1, 0}, {-1, 0, -1, -1}, {-1, -1, 0, -1}, {0, -1, -1, 0}}.
 * @author Gregory Morse
 */
public class A123735 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A123735() {
    super(1, 0);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i != j && Math.abs(i - j) <= 2 ? -1 : 0);
  }
}
