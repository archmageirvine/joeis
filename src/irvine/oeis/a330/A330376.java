package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A330376 Irregular triangle read by rows: T(n,k) is the total number of parts in all partitions of n with Durfee square of size k (n&gt;=1; 1&lt;=k&lt;=floor(sqrt(n))).
 * square of size k (n&gt;=1; 1&lt;=k&lt;=floor(sqrt(n))).
 * @author Gregory Morse
 */
public class A330376 extends BaseTriangle {

  /** Construct the sequence. */
  public A330376() {
    super(1, 1, 1, n -> DurfeePartitionStatistics.sides(n + 1, Mode.PART_COUNT));
  }

  private final DurfeePartitionStatistics mStats = new DurfeePartitionStatistics(Mode.PART_COUNT);

  @Override
  public Z triangleElement(final int n, final int k) {
    return mStats.bySide(n, k);
  }
}
