package irvine.oeis.a142;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A142706 Coefficients of the derivatives of the Eulerian polynomials (with indexing as in A173018).
 * @author Gregory Morse
 */
public class A142706 extends BaseTriangle {
  /** Construct the sequence. */
  public A142706() {
    super(1, 1, 0, n -> n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return Functions.EULERIAN1.z(n + 1, k + 1).multiply(k + 1);
  }
}
