package irvine.oeis.a238;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A238012 Number A(n,k) of partitions of k^n into parts that are at most n with at least one part of each size; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A238012 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A238012() {
    super(0);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return RestrictedPartitionCoefficient.count(Z.valueOf(k).pow(n).subtract((long) n * (n + 1) / 2), n);
  }
}
