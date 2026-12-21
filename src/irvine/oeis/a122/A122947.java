package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A122947 Triangular sequence: 1, 1 - x, -1 - x + x^2, 1 + 3 x + x^2 - x^3, 1 - x - 4 x^2 - x^3 +x^4, -1 - x + 6 x^2 + 8 x^3 + x^4 - x^5, -1 + 3 x + 6 x^2 - 7 x^3 - 10 x^4 - x^5 + x^6.
 * @author Gregory Morse
 */
public class A122947 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A122947() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(((i - 1) & (j - 1)) == 0 ? 1 : 0);
  }
}
