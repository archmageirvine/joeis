package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A355202 Square array read by upwards antidiagonals: T(n,k) = k-th binary digit after the radix point of 1/n, for n &gt;= 1 and k &gt;= 1.
 * n &gt;= 1 and k &gt;= 1.
 * @author Gregory Morse
 */
public class A355202 extends LambdaArray {

  /** Construct the sequence. */
  public A355202() {
    super(1, (n, k) -> Z.TWO.modPow(n, k + 1L).multiply2().divide(k + 1L));
  }
}
