package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A385642 G.f. A(x) satisfies 2*(1-x) = Sum_{n=-oo..+oo} (x - A(x)^n)^(n+1) * (A(x) - x^n)^(n+1).
 * @author Gregory Morse
 */
public class A385642 extends BilateralCoefficientSequence {

  /** Construct the sequence. */
  public A385642() {
    setOffset(1);
  }

  @Override
  protected Z solve(final int n) {
    // Set A = xB. The k = 0 term contributes (1-x)(1-xB).
    Z sum = power(n - 1, 1);
    // The k = 1 term is x^4 (1-B)^4.
    if (n >= 3) {
      final int d = n - 3;
      sum = sum.add(power(d, 0)).subtract(power(d, 1).multiply(4)).add(power(d, 2).multiply(6))
        .subtract(power(d, 3).multiply(4)).add(power(d, 4));
    }
    for (int k = 2; 2 * k <= n + 1; ++k) {
      Z bin = Z.ONE;
      for (int j = 0, d = n - 1 - 2 * k; j <= k + 1 && d >= 0; ++j, d -= k - 1) {
        sum = sum.add(term(d, k + 1 + k * j, 1, -1, k - 1, -1, k + 1).multiply(bin));
        bin = bin.multiply(j - k - 1).divide(j + 1);
      }
    }
    for (int k = 2; 2 * k * (k - 1) <= n + 1; ++k) {
      Z bin = Z.ONE;
      for (int j = 0, d = n + 1 - 2 * k * (k - 1); d >= 0; ++j, d -= k + 1) {
        sum = sum.add(term(d, k * (k - 1 + j), 1, -1, k + 1, 1, 1 - k).multiply(bin));
        bin = bin.multiply(k - 1 + j).divide(j + 1);
      }
    }
    return sum;
  }
}
