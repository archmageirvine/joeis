package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A264399 Triangle read by rows: T(n,k) is the number of partitions of n having k parts with even multiplicities.
 * @author Gregory Morse
 */
public class A264399 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A264399() {
    super(0, 0, 0, 1, 2, 0, n -> (Functions.SQRT.i(8L * (n / 2) + 1) - 1) / 2, true, (p, m) -> (m & 1) == 0 ? 1 : 0);
  }
}
