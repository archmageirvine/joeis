package irvine.oeis.a116;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A116856 Triangle read by rows: T(n,k) is the number of partitions of n into odd parts such that the smallest part is k (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A116856 extends BaseTriangle {

  /** Construct the sequence. */
  public A116856() {
    super(1, 1, 1, r -> (r & 1) == 0 ? r + 1 : (r / 2 | 1));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return IntegerPartition.count(n, p -> p[p.length - 1] == k && Arrays.stream(p).allMatch(i -> (i & 1) == 1));
  }
}
