package irvine.oeis.a238;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A238606 Array: t(n,k) = number of partitions p of n such that the principal antidiagonal of the Ferrers matrix of p has k 1's.
 * @author Gregory Morse
 */
public class A238606 extends BaseTriangle {

  /** Construct the sequence. */
  public A238606() {
    super(1, 1, 1, r -> (int) (Math.sqrt(2.0 * r + 2.25) - 0.5));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return IntegerPartition.count(n, p -> {
      final int size = Math.max(p.length, p[0]);
      int count = 0;
      for (int i = 0; i < p.length; ++i) {
        if (p[i] >= size - i) {
          ++count;
        }
      }
      return count == k;
    });
  }
}
