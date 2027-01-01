package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A371741 Triangle read by rows: g.f. (1 - t)^(-x) * (1 + t)^(3-x).
 * @author Gregory Morse
 */
public class A371741 extends BaseTriangle {

  /** Construct the sequence. */
  public A371741() {
    super(0, 0, 0, n -> n / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final int m = n / 2;
    final Z s = Functions.STIRLING1.z(m, k).abs();
    final Z t = m == 0 ? Z.ZERO : Functions.STIRLING1.z(m - 1, k).abs().multiply(m);
    return (n & 1) == 0 ? s.add(t.multiply(3)) : s.multiply(3).add(t);
  }
}
