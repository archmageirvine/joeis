package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A305556 Irregular triangle read by rows: T(n,k) is the number of superdiagonal bargraphs with area n and with k columns.
 * @author Gregory Morse
 */
public class A305556 extends BaseTriangle {

  /** Construct the sequence. */
  public A305556() {
    super(1, 1, 1, n -> (Functions.SQRT.i(8L * (n + 1) + 1) - 1) / 2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return Binomial.binomial(n - 1 - (long) k * (k - 1) / 2, k - 1);
  }
}
