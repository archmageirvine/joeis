package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A117147 Triangle read by rows: T(n,k) is the number of partitions of n with k parts in which no part occurs more than 3 times (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A117147 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A117147() {
    super(1, 1, 1, 1, 1, 1, n -> (Functions.SQRT.i(24L * n + 24) - 3) / 2, false, (p, m) -> m <= 3 ? m : -1);
  }
}
