package irvine.oeis.a265;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A265253 Triangle read by rows: T(n,k) is the number of partitions of n having k even singletons (n,k&gt;=0).
 * @author Gregory Morse
 */
public class A265253 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A265253() {
    super(0, 0, 0, 1, 1, 0, n -> (Functions.SQRT.i(4L * n + 1) - 1) / 2, true, (p, m) -> (p & 1) == 0 && m == 1 ? 1 : 0);
  }
}
