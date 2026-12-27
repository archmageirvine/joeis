package irvine.oeis.a260;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a081.A081362;
import irvine.oeis.triangle.Triangle;

/**
 * A260875 Square array read by ascending antidiagonals: number of m-shape complementary Bell numbers.
 * @author Gregory Morse
 */
public class A260875 extends Triangle {

  private final Sequence mBoundary;
  private final int mShift;

  protected A260875(final Sequence boundary, final int shift) {
    super(1);
    mBoundary = boundary;
    mShift = shift;
  }

  /** Construct the sequence. */
  public A260875() {
    this(new A081362(), 1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final int m = n - k;
    if (m == 0) {
      return mBoundary.next();
    }
    if (k == 0) {
      return Z.ONE;
    }
    // In the unordered case the first block must contain a distinguished element.
    Z sum = Z.ZERO;
    for (int j = 0; j < k; ++j) {
      sum = sum.subtract(Binomial.binomial((long) m * k - mShift, (long) m * j).multiply(get(m + j, j)));
    }
    return sum;
  }
}
