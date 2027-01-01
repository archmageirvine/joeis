package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A371740 Triangle read by rows: g.f. (1 - t)^(-x) * (1 + t)^(2-x).
 * @author Gregory Morse
 */
public class A371740 extends BaseTriangle {

  /** Construct the sequence. */
  public A371740() {
    super(0, 0, 0, n -> n / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final int m = n / 2;
    final Z s = Functions.STIRLING1.z(m, k).abs();
    if ((n & 1) == 1) {
      return s.multiply(n + 1);
    }
    return m == 0 ? s : s.add(Functions.STIRLING1.z(m - 1, k).abs().multiply(m));
  }
}
