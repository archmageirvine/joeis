package irvine.oeis.a116;

import irvine.math.z.Z;
import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A116464 Triangle read by rows: T(n,k) is the number of partitions of n into odd parts and having Durfee square of size k (n&gt;=1, k&gt;=1).
 * size k (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A116464 extends BaseTriangle {

  /** Construct the sequence. */
  public A116464() {
    super(1, 1, 1, n -> DurfeePartitionStatistics.sides(n + 1, Mode.ODD));
  }

  private final DurfeePartitionStatistics mStats = new DurfeePartitionStatistics(Mode.ODD);

  @Override
  public Z triangleElement(final int n, final int k) {
    return mStats.bySide(n, k);
  }
}
