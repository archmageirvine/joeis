package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Generalized Stirling triangles with falling factorial column weights.
 * @author Gregory Morse
 */
public class FallingFactorialStirlingTriangle extends Triangle {

  private final int mDegree;

  /**
   * Construct the triangle.
   * @param degree number of factors in a column weight
   */
  protected FallingFactorialStirlingTriangle(final int degree) {
    super(1);
    mDegree = degree;
  }

  static Z weight(final int k, final int degree) {
    Z w = Z.ONE;
    for (int j = 0; j < degree; ++j) {
      w = w.multiply(k + (long) j);
    }
    return w;
  }

  @Override
  protected Z compute(final int n, final int k) {
    return n == 0 ? Z.ONE : get(n - 1, k - 1).add(get(n - 1, k).multiply(weight(k + 1, mDegree)));
  }
}
