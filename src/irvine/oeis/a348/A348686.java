package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.a347.A347928;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A348686 Array read by ascending antidiagonals: T(n, k) = P(n, k) where P(n, x) are the scaled Mandelbrot-Larsen polynomials defined in A347928.
 * @author Gregory Morse
 */
public class A348686 extends LambdaTriangle {

  private A348686(final A347928 triangle) {
    super(1, 1, 1, (n, k) -> {
      final int row = n + 1 - k;
      Z sum = Z.ZERO;
      for (int j = row; j >= 0; --j) {
        sum = sum.multiply(k).add(triangle.a(row, j));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A348686() {
    this(new A347928());
  }
}
