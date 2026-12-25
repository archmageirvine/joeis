package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A116664 Triangle read by rows: T(n,k) is the number of partitions of n into odd parts and having exactly k parts that appear exactly once (n&gt;=0, k&gt;=0).
 * @author Gregory Morse
 */
public class A116664 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A116664() {
    super(0, 0, 0, 2, 1, 0, n -> Functions.SQRT.i(n), false, (p, m) -> m == 1 ? 1 : 0);
  }
}
