package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A123940 A Caratheodory-Fejer Theorem set of matrices whose characteristic polynomials produce a triangular sequence: {{a[n],...,a[0]}, {a[n-1],...,a[0],0}, ..., {a[0],0,...,0}}.
 * @author Gregory Morse
 */
public class A123940 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A123940() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Functions.FIBONACCI.z(Math.max(0, n + 2 - i - j));
  }
}
