package irvine.oeis.a157;

import irvine.oeis.a001.A001263;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A157243 Triangle T(n, k) = A001263(n*f(n,k) + 1, f(n,k) + 1), where f(n, k) = k if k &lt;= floor(n/2) otherwise n-k, read by rows.
 * @author Gregory Morse
 */
public class A157243 extends LambdaTriangle {

  private static final A001263 NARAYANA = new A001263();

  /** Construct the sequence. */
  public A157243() {
    super(0, (n, k) -> {
      final long f = Math.min(k, n - k);
      return NARAYANA.a(n * f + 1, f + 1);
    });
  }
}
