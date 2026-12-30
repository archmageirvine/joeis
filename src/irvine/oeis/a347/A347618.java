package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.partition.RestrictedPartitionCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A347618 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where T(n,k) is the number of partitions of n^k into n or more parts.
 * @author Gregory Morse
 */
public class A347618 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A347618() {
    super(0, 0, 0, -1, (n, k) -> {
      final Z m = Z.valueOf(n).pow(k);
      return n == 0 ? Z.ONE : Functions.PARTITIONS.z(m).subtract(RestrictedPartitionCoefficient.count(m, n - 1));
    });
  }
}
