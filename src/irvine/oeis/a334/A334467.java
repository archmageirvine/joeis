package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.a323.A323345;
import irvine.oeis.triangle.LambdaArray;

/**
 * A334467 Square array read by antidiagonals upwards: T(n,k) is the sum of all parts of all partitions of n into consecutive parts that differ by k, with n &gt;= 1, k &gt;= 0.
 * consecutive parts that differ by k, with n &gt;= 1, k &gt;= 0.
 * @author Gregory Morse
 */
public class A334467 extends LambdaArray {

  /** Construct the sequence. */
  public A334467() {
    super(1, 0, 0, 1, (n, k) -> Z.valueOf(A323345.count(n + 1L, k, false)).multiply(n + 1L));
  }
}
