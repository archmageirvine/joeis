package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A244130 Triangle read by rows: coefficients T(n,k) of a binomial decomposition of n as Sum_{k=0..n} T(n,k)*binomial(n,k).
 * @author Gregory Morse
 */
public class A244130 extends LambdaTriangle {

  /** Construct the sequence. */
  public A244130() {
    super(0, (n, k) -> k == 0 ? Z.ZERO : Z.valueOf(-k).pow(k - 1).multiply(Z.valueOf(1 + k).pow(n - k)));
  }
}
