package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A244122 Triangle read by rows: coefficients T(n,k) of a binomial decomposition of n^n as Sum(k=0..n)T(n,k)*binomial(n,k).
 * @author Gregory Morse
 */
public class A244122 extends LambdaTriangle {

  /** Construct the sequence. */
  public A244122() {
    super(0, (n, k) -> k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : Z.valueOf(n + k).pow(k - 1).multiply(Z.valueOf(-k).pow(n - k)).multiply(n));
  }
}
