package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A276426 Triangle read by rows: T(n,k) is the number of integer partitions of n having k distinct odd parts (n&gt;=0).
 * @author Gregory Morse
 */
public class A276426 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A276426() {
    super(0, 0, 0, 1, 1, 0, n -> Functions.SQRT.i(n), false, (p, m) -> p & 1);
  }
}
