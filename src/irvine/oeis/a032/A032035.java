package irvine.oeis.a032;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A032035 Number of increasing rooted 2,3 cacti (triangular cacti with bridges) with n-1 nodes.
 * @author Sean A. Irvine
 */
public class A032035 extends CachedSequence {

  private final int mOrder;

  /**
   * Construct the solution of (1 - y) y^(order) = 1 with all initial
   * derivatives equal to 1 except y(0) = 0.
   * @param order derivative order
   */
  protected A032035(final int order) {
    super(1);
    mOrder = order;
  }

  /** Construct the sequence. */
  public A032035() {
    this(2);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= mOrder) {
      return n == 0 ? Z.ZERO : Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n - mOrder; ++k) {
      sum = sum.add(Binomial.binomial(n - mOrder, k).multiply(a(k)).multiply(a(n - k)));
    }
    return sum;
  }
}
