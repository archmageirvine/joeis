package irvine.oeis.a389;

import java.util.Arrays;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A389344 Irregular triangle read by rows: T(n,k) is the number of partitions of n into k distinct parts containing k as a part.
 * @author Gregory Morse
 */
public class A389344 extends BaseTriangle {

  /** Construct the sequence. */
  public A389344() {
    super(1, 1, 1, r -> (int) (Math.sqrt(2.0 * r + 2.25) - 0.5));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return DistinctPartsPartition.count(n, p -> p.length == k && Arrays.stream(p).anyMatch(i -> i == k));
  }
}
