package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A336225 Table read by antidiagonals: T(n, k) = digitsum(n*k) with n &gt;= 0 and k &gt;= 0.
 * @author Gregory Morse
 */
public class A336225 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A336225() {
    super(0, 0, 0, 1, (n, k) -> Functions.DIGIT_SUM.z(10, Z.valueOf(n).multiply(k)));
  }
}
