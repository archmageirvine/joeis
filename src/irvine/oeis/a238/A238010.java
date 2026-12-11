package irvine.oeis.a238;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A238010 Number A(n,k) of partitions of k^n into parts that are at most n; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A238010 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A238010() {
    super(0);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return RestrictedPartitionCoefficient.count(Z.valueOf(k).pow(n), n);
  }
}
