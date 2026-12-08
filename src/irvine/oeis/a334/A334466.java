package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.a323.A323345;
import irvine.oeis.triangle.LambdaArray;

/**
 * A334466 Square array read by antidiagonals upwards: T(n,k) is the total number of parts in all partitions of n into consecutive parts that differ by k, with n &gt;= 1, k &gt;= 0.
 * into consecutive parts that differ by k, with n &gt;= 1, k &gt;= 0.
 * @author Gregory Morse
 */
public class A334466 extends LambdaArray {

  /** Construct the sequence. */
  public A334466() {
    super(1, 0, 0, 1, (n, k) -> Z.valueOf(A323345.count(n + 1L, k, true)));
  }
}
