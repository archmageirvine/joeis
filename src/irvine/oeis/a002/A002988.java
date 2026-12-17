package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A002988 Number of trimmed trees with n nodes.
 * @author Sean A. Irvine
 */
public class A002988 extends CachedSequence {

  private final A002955 mRooted;

  /**
   * Construct the sequence.
   * @param rooted corresponding rooted tree counts
   */
  protected A002988(final A002955 rooted) {
    super(0);
    mRooted = rooted;
  }

  /** Construct the sequence. */
  public A002988() {
    this(new A002955());
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    // Unroot at an edge, counting each unordered pair of distinct trees once.
    Z sum = mRooted.a(n);
    for (int k = 1; k < n - k; ++k) {
      sum = sum.subtract(mRooted.a(k).multiply(mRooted.a(n - k)));
    }
    if ((n & 1) == 0) {
      final Z t = mRooted.a(n / 2);
      sum = sum.subtract(t.multiply(t.subtract(1)).divide2());
    }
    return sum;
  }
}
