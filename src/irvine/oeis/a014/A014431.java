package irvine.oeis.a014;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A014431 a(1) = 1, a(2) = 2, a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ...+ a(n-2)*a(2) for n &gt;= 3.
 * @author Sean A. Irvine
 */
public class A014431 extends CachedSequence {

  private final Z mSecond;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param second second term
   */
  protected A014431(final int offset, final long second) {
    super(offset);
    mSecond = Z.valueOf(second);
  }

  /** Construct the sequence. */
  public A014431() {
    this(1, 2);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    final int start = getOffset();
    if (n <= start + 1) {
      return n == start ? Z.ONE : mSecond;
    }
    Z sum = Z.ZERO;
    for (int k = start; k < n - 1; ++k) {
      sum = sum.add(a(k).multiply(a(n - 1 - k + start)));
    }
    return sum;
  }
}
