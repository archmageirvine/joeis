package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A268187 Triangle read by rows: T(n,k) is the number of no-leg partitions of n having Durfee square of size k (n &gt;= 1, 1 &lt;= k &lt;= floor(sqrt(n))). Also, number of no-arm partitions of n having Durfee square of size k.
 * &gt;= 1, 1 &lt;= k &lt;= floor(sqrt(n))). Also, number of no-arm partitions of n having Durfee square of size k.
 * @author Gregory Morse
 */
public class A268187 extends BaseTriangle {

  /** Construct the sequence. */
  public A268187() {
    super(1, 1, 1, n -> DurfeePartitionStatistics.sides(n + 1, Mode.NO_LEG));
  }

  private final DurfeePartitionStatistics mStats = new DurfeePartitionStatistics(Mode.NO_LEG);

  @Override
  public Z triangleElement(final int n, final int k) {
    return mStats.bySide(n, k);
  }
}
