package irvine.oeis.a366;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A366154 Irregular triangle read by rows: T(n,k) is the number of integer partitions of n with at least one part a_i such that a_i - a_{i+k} = k.
 * @author Gregory Morse
 */
public class A366154 extends BaseTriangle {

  /** Construct the sequence. */
  public A366154() {
    super(0, 0, 0, r -> Math.max(1, (r + 1) / 2));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return n == 0 ? Z.ZERO : IntegerPartition.count(n, p -> {
      for (int i = k; i < p.length; ++i) {
        if (p[i - k] - p[i] == k) {
          return true;
        }
      }
      return false;
    });
  }
}
