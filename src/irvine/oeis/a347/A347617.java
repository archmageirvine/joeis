package irvine.oeis.a347;

import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A347617 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where T(n,k) is the number of partitions of n^k into exactly n parts.
 * @author Gregory Morse
 */
public class A347617 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A347617() {
    super(0, 0, 0, -1, (n, k) -> RestrictedPartitionCoefficient.count(Z.valueOf(n).pow(k).subtract(n), n));
  }
}
