package irvine.oeis.a326;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a317.A317776;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A326517 Number of normal multiset partitions of weight n where each part has a different size.
 * @author Gregory Morse
 */
public class A326517 extends A317776 {

  private final boolean mSets;

  protected A326517(final boolean sets) {
    mSets = sets;
  }

  /** Construct the sequence. */
  public A326517() {
    this(false);
  }

  @Override
  protected Sequence partitions(final int labels) {
    // At most one block of each size d: product of (1 + c(d) x^d).
    return new FromLogDerivative(new Sequence1() {
      private int mN;

      @Override
      public Z next() {
        ++mN;
        Z sum = Z.ZERO;
        for (int d = 1; d <= mN; ++d) {
          if (mN % d == 0) {
            final Z types = Binomial.binomial(mSets ? labels : labels + d - 1, d);
            sum = sum.subtract(types.negate().pow(mN / d).multiply(d));
          }
        }
        return sum;
      }
    }) { }.skip(1);
  }
}
