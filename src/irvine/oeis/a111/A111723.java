package irvine.oeis.a111;

import java.util.ArrayList;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000296;

/**
 * A111723 Number of partitions of an n-set with an odd number of blocks of size 1.
 * @author Georg Fischer
 */
public class A111723 extends Sequence1 {

  private final A000296 mPartitions = new A000296();
  private final ArrayList<Z> mCounts = new ArrayList<>();
  private final int mParity;

  /**
   * Construct the sequence.
   * @param parity required parity of the number of singleton blocks
   */
  protected A111723(final int parity) {
    mParity = parity;
    mCounts.add(mPartitions.next());
  }

  /** Construct the sequence. */
  public A111723() {
    this(1);
  }

  @Override
  public Z next() {
    // Choose the singleton elements, then partition the rest without singletons.
    final int n = mCounts.size();
    mCounts.add(mPartitions.next());
    Z sum = Z.ZERO;
    for (int k = mParity; k <= n; k += 2) {
      sum = sum.add(Binomial.binomial(n, k).multiply(mCounts.get(n - k)));
    }
    return sum;
  }
}
