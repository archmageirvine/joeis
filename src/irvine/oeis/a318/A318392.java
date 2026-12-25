package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.recur.PartitionPairCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A318392 Regular triangle where T(n,k) is the number of pairs of set partitions of {1,...,n} with join of length k.
 * @author Gregory Morse
 */
public class A318392 extends Triangle {

  /** Construct the sequence. */
  public A318392() {
    super(1);
  }

  private final PartitionPairCounts mCounts = new PartitionPairCounts();

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.byJoin(n + 1, k + 1);
  }
}
