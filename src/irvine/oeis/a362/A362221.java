package irvine.oeis.a362;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A362221 Irregular triangle read by rows: T(n, k) is the number of partitions of n into exactly k distinct parts between the members of [k^2].
 * @author Gregory Morse
 */
public class A362221 extends BaseTriangle {

  /** Construct the sequence. */
  public A362221() {
    super(1, 1, 1, r -> (int) (Math.sqrt(2.0 * r + 2.25) - 0.5));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return DistinctPartsPartition.count(n, p -> p.length == k && p[0] <= (long) k * k);
  }
}
