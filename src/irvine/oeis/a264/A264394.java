package irvine.oeis.a264;

import java.util.Arrays;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A264394 Triangle read by rows: T(n,k) is the number of partitions of n having k Mersenne number parts (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A264394 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A264394() {
    super(0, false, (n, p) -> (int) Arrays.stream(p).filter(k -> (k & (k + 1)) == 0).count());
  }
}
