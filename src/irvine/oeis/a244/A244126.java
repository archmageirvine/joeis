package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A244126 Triangle read by rows: coefficients T(n,k) of a binomial decomposition of 2^n-1 as Sum(k=0..n)T(n,k)*binomial(n,k).
 * @author Gregory Morse
 */
public class A244126 extends LambdaTriangle {

  /** Construct the sequence. */
  public A244126() {
    super(0, (n, k) -> k == 0 ? Z.ZERO : Z.valueOf(1 + k).pow(k - 1).multiply(Z.valueOf(1 - k).pow(n - k)));
  }
}
