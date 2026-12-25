package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A116595 Triangle read by rows: T(n,k) is the number of partitions of n having exactly k parts that appear exactly once (n&gt;=0, k&gt;=0).
 * @author Gregory Morse
 */
public class A116595 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A116595() {
    super(0, 0, 0, 1, 1, 0, n -> (Functions.SQRT.i(8L * n + 1) - 1) / 2, false, (p, m) -> m == 1 ? 1 : 0);
  }
}
