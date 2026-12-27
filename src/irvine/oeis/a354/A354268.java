package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A354268 Table read by rows. T(n, k) = (n + k)^(n - 1) for n &gt;= 1 and 0 &lt;= k &lt;= n, T(0, 0) = 0.
 * @author Gregory Morse
 */
public class A354268 extends LambdaTriangle {

  /** Construct the sequence. */
  public A354268() {
    super(0, (n, k) -> n == 0 ? Z.ZERO : Z.valueOf((long) n + k).pow(n - 1));
  }
}
