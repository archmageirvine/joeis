package irvine.oeis.a230;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A230025 Triangular array:  t(n, k) = number of occurrences of k as the number of outliers in all the partitions of n.
 * @author Gregory Morse
 */
public class A230025 extends BaseTriangle {

  /** Construct the sequence. */
  public A230025() {
    super(1, 1, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return IntegerPartition.count(n, p -> {
      final int[] dual = IntegerPartition.dual(p);
      int outliers = 0;
      for (int i = 0; i < p.length; ++i) {
        outliers += Math.max(0, p[i] - (i < dual.length ? dual[i] : 0));
      }
      return outliers == k;
    });
  }
}
