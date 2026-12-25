package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A133399 Triangle T(n,k) = number of forests of labeled rooted trees with n nodes, containing exactly k trees of height one, all others having height zero (n&gt;=0, 0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A133399 extends BaseTriangle {
  /** Construct the sequence. */
  public A133399() {
    super(0, 0, 0, n -> n / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return Binomial.binomial(n, k).multiply(Functions.FACTORIAL.z(k)).multiply(Functions.STIRLING2.z(n - k + 1, k + 1));
  }
}
