package irvine.oeis.a209;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A209354 Triangular array:  T(n,k) = number of partitions of n for which (maximal term)-(minimal term)=k, if 0&lt;=k&lt;n, and T(n,n)=1.
 * @author Gregory Morse
 */
public class A209354 extends BaseTriangle {

  /** Construct the sequence. */
  public A209354() {
    super(1, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return n == k ? Z.ONE : IntegerPartition.count(n, p -> p.length > 1 && p[0] - p[p.length - 1] == k);
  }
}
