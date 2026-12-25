package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A264052 Triangle read by rows: T(n,k) (n&gt;=0, 0&lt;=k&lt;=A259361(n)) is the number of integer partitions of n having k distinct parts occurring at least twice.
 * @author Gregory Morse
 */
public class A264052 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A264052() {
    super(0, 0, 0, 1, 1, 0, n -> (Functions.SQRT.i(8L * (n / 2) + 1) - 1) / 2, false, (p, m) -> m >= 2 ? 1 : 0);
  }
}
