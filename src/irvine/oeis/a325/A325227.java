package irvine.oeis.a325;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A325227 Regular triangle read by rows where T(n,k) is the number of integer partitions of n such that the lesser of the maximum part and the number of parts is k.
 * @author Gregory Morse
 */
public class A325227 extends BaseTriangle {

  /** Construct the sequence. */
  public A325227() {
    super(1, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return k == 0 ? Z.ZERO : IntegerPartition.count(n, p -> Math.min(p.length, p[0]) == k);
  }
}
