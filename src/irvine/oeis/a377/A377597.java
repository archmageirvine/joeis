package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A377597 Table read by antidiagonals: T(n,k) = (n*k)!/(n^k*k!), n &gt;=1, k &gt;= 0.
 * @author Gregory Morse
 */
public class A377597 extends LambdaArray {

  /** Construct the sequence. */
  public A377597() {
    super(1,
      (n, k) -> Functions.FACTORIAL.z((n + 1L) * k).divide(Z.valueOf(n + 1L).pow(k).multiply(Functions.FACTORIAL.z(k))));
  }
}
