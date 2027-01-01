package irvine.oeis.a343;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A343348 Irregular triangle read by rows where T(n,k) is the number of strict integer partitions of n with least gap k.
 * @author Gregory Morse
 */
public class A343348 extends BaseTriangle {

  /** Construct the sequence. */
  public A343348() {
    super(0, 0, 1, r -> (int) (Math.sqrt(2.0 * r + 2) + 0.5));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    return DistinctPartsPartition.count(n, p -> {
      int gap = 1;
      while (gap <= p.length && p[p.length - gap] == gap) {
        ++gap;
      }
      return gap == k;
    });
  }
}
