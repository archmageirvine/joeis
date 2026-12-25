package irvine.oeis.a265;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A265255 Triangle read by rows: T(n,k) is the number of partitions of n having k odd singletons (n, k &gt;=0).
 * @author Gregory Morse
 */
public class A265255 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A265255() {
    super(0, 0, 0, 1, 1, 0, n -> Functions.SQRT.i(n), true, (p, m) -> (p & 1) == 1 && m == 1 ? 1 : 0);
  }
}
