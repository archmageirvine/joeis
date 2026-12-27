package irvine.oeis.a317;

import java.util.ArrayList;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransform;

/**
 * A317776 Number of strict multiset partitions of normal multisets of size n, where a multiset is normal if it spans an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A317776 extends Sequence0 {

  private final ArrayList<Sequence> mSeq = new ArrayList<>();
  private int mIndex = -1;

  protected Sequence partitions(final int labels) {
    return new EulerTransform(1) {
      @Override
      protected Z advance() {
        // Replace each 1 + x^k by (1 - x^(2k))/(1 - x^k).
        final Z t = Binomial.binomial(labels + mN - 1, mN);
        return (mN & 1) == 0 ? t.subtract(Binomial.binomial(labels + mN / 2 - 1, mN / 2)) : t;
      }
    };
  }

  @Override
  public Z next() {
    if (++mIndex == 0) {
      return Z.ONE;
    }
    final int labels = mIndex;
    final Sequence seq = partitions(labels);
    for (int i = 1; i < labels; ++i) {
      seq.next();
    }
    mSeq.add(seq);
    final Z[] counts = new Z[labels + 1];
    counts[0] = Z.ZERO;
    for (int j = 1; j <= labels; ++j) {
      counts[j] = mSeq.get(j - 1).next();
    }
    // The j-th forward difference at 0 counts objects using all j labels.
    Z sum = Z.ZERO;
    for (int k = 1; k <= labels; ++k) {
      for (int j = labels; j >= k; --j) {
        counts[j] = counts[j].subtract(counts[j - 1]);
      }
      sum = sum.add(counts[k]);
    }
    return sum;
  }
}
