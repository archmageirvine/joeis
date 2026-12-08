package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A115720 Triangle T(n,k) is the number of partitions of n with Durfee square k.
 * @author Gregory Morse
 */
public class A115720 extends BaseTriangle {

  /** Construct the sequence. */
  public A115720() {
    super(0, 0, 0, n -> DurfeePartitionStatistics.sides(n, Mode.ALL) + 1);
  }

  private final DurfeePartitionStatistics mStats = new DurfeePartitionStatistics(Mode.ALL);

  @Override
  public Z triangleElement(final int n, final int k) {
    return mStats.bySide(n, k);
  }
}
