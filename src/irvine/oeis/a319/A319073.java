package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaArray;

/**
 * A319073 Square array read by antidiagonals upwards: T(n,k) = k*sigma(n), n &gt;= 1, k &gt;= 1.
 * @author Gregory Morse
 */
public class A319073 extends LambdaArray {

  /** Construct the sequence. */
  public A319073() {
    super(1, (n, k) -> Functions.SIGMA1.z(k + 1L).multiply(n + 1L));
  }
}
