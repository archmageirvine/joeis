package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.recur.PartitionPairCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A318391 Regular triangle where T(n,k) is the number of pairs of set partitions of {1,...,n} with meet of length k.
 * @author Gregory Morse
 */
public class A318391 extends Triangle {

  /** Construct the sequence. */
  public A318391() {
    super(1);
  }

  private final PartitionPairCounts mCounts = new PartitionPairCounts();

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.byMeet(n + 1, k + 1);
  }
}
