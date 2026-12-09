package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A115994 Triangle read by rows: T(n,k) is number of partitions of n with Durfee square of size k (n&gt;=1; 1&lt;=k&lt;=floor(sqrt(n))).
 * 1&lt;=k&lt;=floor(sqrt(n))).
 * @author Gregory Morse
 */
public class A115994 extends BaseTriangle {

  /** Construct the sequence. */
  public A115994() {
    super(1, 1, 1, n -> DurfeePartitionStatistics.sides(n + 1, Mode.ALL));
  }

  private final DurfeePartitionStatistics mStats = new DurfeePartitionStatistics(Mode.ALL);

  @Override
  public Z triangleElement(final int n, final int k) {
    return mStats.bySide(n, k);
  }
}
