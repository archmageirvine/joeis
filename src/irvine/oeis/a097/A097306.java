package irvine.oeis.a097;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A097306 Array of number of partitions of n with odd parts not exceeding 2*m-1 with m in {1, 2, ..., ceiling(n/2)}.
 * @author Gregory Morse
 */
public class A097306 extends BaseTriangle {

  /** Construct the sequence. */
  public A097306() {
    super(1, 1, 1, r -> r / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return IntegerPartition.count(n, p -> p[0] <= 2 * k - 1 && Arrays.stream(p).allMatch(i -> (i & 1) == 1));
  }
}
