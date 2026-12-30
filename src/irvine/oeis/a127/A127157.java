package irvine.oeis.a127;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A127157 Triangle read by rows: T(n,k) is the number of ordered trees with n edges and 2k nodes of odd degree (not outdegree; 1 &lt;= k &lt;= ceiling(n/2)).
 * @author Gregory Morse
 */
public class A127157 extends BaseTriangle {

  /** Construct the sequence. */
  public A127157() {
    super(1, 1, 1, n -> n / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    // Planted trees satisfy F = z(u + F)/(1 - F^2); the root series is 1 + F^2/z.
    return Binomial.binomial(n + 1, 2L * k).multiply(Binomial.binomial(n + k - 1, k - 1)).multiply2().divide(n + 1);
  }
}
