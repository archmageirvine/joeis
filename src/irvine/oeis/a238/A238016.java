package irvine.oeis.a238;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A238016 Number A(n,k) of partitions of n^k into parts that are at most n; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A238016 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A238016() {
    super(0, 0, 0, -1, (n, k) -> RestrictedPartitionCoefficient.count(Z.valueOf(n).pow(k), n));
  }
}
