package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A118806 Triangle read by rows: T(n,k) is the number of partitions of n having k parts of multiplicity 3 (n,k&gt;=0).
 * @author Gregory Morse
 */
public class A118806 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A118806() {
    super(0, 0, 0, 1, 1, 0, n -> (Functions.SQRT.i(8L * (n / 3) + 1) - 1) / 2, true, (p, m) -> m == 3 ? 1 : 0);
  }
}
