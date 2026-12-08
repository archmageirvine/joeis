package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A355068 Square array read by upwards antidiagonals: T(n,k) = k-th digit after the decimal point in decimal expansion of 1/n, for n &gt;= 1 and k &gt;= 1.
 * expansion of 1/n, for n &gt;= 1 and k &gt;= 1.
 * @author Gregory Morse
 */
public class A355068 extends LambdaArray {

  /** Construct the sequence. */
  public A355068() {
    super(1, (n, k) -> Z.TEN.modPow(n, k + 1L).multiply(10).divide(k + 1L));
  }
}
