package irvine.oeis.a288;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A288797 Square array a(p,q) = p^2 + q^2 - 2*p - 2*q + 2*gcd(p,q), p &gt;= 1, q &gt;= 1, read by antidiagonals.
 * @author Gregory Morse
 */
public class A288797 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A288797() {
    super(1, 1, 1, -1, (n, k) -> Z.valueOf(n - 1).square().add(Z.valueOf(k - 1).square())
      .add(Functions.GCD.z(n, k).subtract(1).multiply2()));
  }
}
