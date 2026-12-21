package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A123974 Fibonacci central tridiagonal matrices as a triangular sequence from a recursive polynomial definition.
 * @author Gregory Morse
 */
public class A123974 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A123974() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return i == j ? Functions.FIBONACCI.z(i) : Math.abs(i - j) == 1 ? Z.NEG_ONE : Z.ZERO;
  }
}
