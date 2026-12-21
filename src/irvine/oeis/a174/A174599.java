package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.a154.A154646;

/**
 * A174599 Triangle T(n, k) = A154646(n,k) - A154646(n,0) + 1, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A174599 extends A154646 {

  private final int mQ;

  /**
   * Construct the normalized triangle.
   * @param q common difference of the two arithmetic progressions
   */
  protected A174599(final int q) {
    mQ = q;
  }

  /** Construct the sequence. */
  public A174599() {
    this(3);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return coefficient(n, k, mQ, 1).add(coefficient(n, k, mQ, mQ - 1)).subtract(Z.valueOf(mQ - 1).pow(n));
  }
}
