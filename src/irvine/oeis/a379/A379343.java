package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A379343 Square array read by upward antidiagonals: T(n,k) = (2*(k+n-1)^2 + 2*k - 2*n + 3 + (-2*k - 2*n + 3)*(-1)^n - (-1)^k + (-2*k - 2*n + 1)*(-1)^(k+n))/4.
 * 3)*(-1)^n - (-1)^k + (-2*k - 2*n + 1)*(-1)^(k+n))/4.
 * @author Gregory Morse
 */
public class A379343 extends LambdaArray {

  /** Construct the sequence. */
  public A379343() {
    super(1, 1, 1, 1, A379343::term);
  }

  private static Z term(final long n, final long k) {
    final long s = k + n - 1;
    return Z.valueOf(s).square().multiply2().add(2 * (k - n) + 3)
      .add(Z.NEG_ONE.pow(n).multiply(1 - 2 * s))
      .subtract(Z.NEG_ONE.pow(k))
      .subtract(Z.NEG_ONE.pow(k + n).multiply(2 * s + 1)).divide(4);
  }
}
