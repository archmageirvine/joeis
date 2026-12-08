package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.ProgressionPartitionRows;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A285898 Triangle read by row: T(n,k) = number of partitions of n into exactly k consecutive parts (1 &lt;= k &lt;= n).
 * &lt;= n).
 * @author Gregory Morse
 */
public class A285898 extends LambdaTriangle {

  /** Construct the sequence. */
  public A285898() {
    super(1, 1, 1,
      (n, k) -> Z.valueOf(ProgressionPartitionRows.first(n, k, 1) > 0 ? 1 : 0));
  }
}
