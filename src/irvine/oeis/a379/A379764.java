package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A379764 G.f. A(x) satisfies Sum_{n=-oo..+oo} (4^n*A(x)^n - 4*A(x))^(n+1) = 2*theta_4(x) = 2*Sum_{n=-oo..+oo} (-x)^(n^2).
 * @author Gregory Morse
 */
public class A379764 extends BilateralCoefficientSequence {

  /** Construct the sequence. */
  public A379764() {
    setOffset(1);
  }

  @Override
  protected Z solve(final int n) {
    // Set T = 4*A. Expand (T^k - T)^(k+1) in powers of T.
    final int root = (int) Math.sqrt(n + 1L);
    Z sum = root * root == n + 1 ? Z.valueOf((root & 1) == 0 ? -1 : 1) : Z.ZERO;
    for (int k = 2; k <= n; ++k) {
      Z bin = Z.ONE;
      for (int i = 0, d = k + 1; i <= k + 1 && d <= n + 1; ++i, d += k - 1) {
        sum = sum.signedAdd(((i + k) & 1) != 0, power(n + 1 - d, d).multiply(bin).shiftLeft(2 * d - 2));
        bin = bin.multiply(k + 1 - i).divide(i + 1);
      }
    }
    for (int k = 2; k * (k - 1) <= n + 1; ++k) {
      Z bin = Z.ONE;
      for (int i = 0, d = k * (k - 1); d <= n + 1; ++i, d += k + 1) {
        sum = sum.add(power(n + 1 - d, d).multiply(bin).shiftLeft(2 * d - 2));
        bin = bin.multiply(k - 1 + i).divide(i + 1);
      }
    }
    return sum;
  }
}
