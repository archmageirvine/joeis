package irvine.oeis.a116;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A116799 Triangle read by rows: T(n,k) is the number of partitions of n into odd parts such that the largest part is k (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A116799 extends BaseTriangle {

  /** Construct the sequence. */
  public A116799() {
    super(1, 1, 1, r -> r | 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return IntegerPartition.count(n, p -> p[0] == k && Arrays.stream(p).allMatch(i -> (i & 1) == 1));
  }
}
