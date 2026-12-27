package irvine.oeis.a001;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A001892 Number of permutations of (1,...,n) having n-2 inversions (n&gt;=2).
 * @author Sean A. Irvine
 */
public class A001892 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A001892(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A001892() {
    super(2);
  }

  protected int delta() {
    return 1;
  }

  private int mN = delta();

  @Override
  public Z next() {
    final int r = ++mN - 1 - delta();
    // Up to degree r the inversion enumerator is Euler's product divided by (1-x)^n.
    Z sum = Z.ZERO;
    Z binomial = Binomial.binomial(mN + r - 1, r);
    for (int k = 0, j = 0; j <= r; ++k) {
      final long left = (long) k * (3L * k - 1) / 2;
      final long right = left + k;
      while (j <= right && j <= r) {
        if (j == left || j == right) {
          sum = sum.signedAdd((k & 1) == 0, binomial);
        }
        ++j;
        if (j <= r) {
          binomial = binomial.multiply(r - j + 1).divide(mN + r - j);
        }
      }
    }
    return sum;
  }
}
