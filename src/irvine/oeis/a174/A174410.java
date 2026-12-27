package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A174410 A product triangle sequence based on:a=2;f(n, a) = f(n - 1, a) + a*f(n - 2, a); c(n,a)=If[n == 0, 1, Product[f(i, a)*f(i + 1, a), {i, 1, n}]]; t(n,m,a)=If[Floor[n/2] &gt;= m, c(n, a)/c(n - m, a), c(n, a)/c(m, a)].
 * @author Gregory Morse
 */
public class A174410 extends LambdaTriangle {
  private static Z product(final int n, final int k, final int a) {
    Z prev = Z.ZERO;
    Z curr = Z.ONE;
    Z prod = Z.ONE;
    for (int i = 1; i <= n; ++i) {
      final Z next = curr.add(prev.multiply(a));
      if (i > Math.max(k, n - k)) {
        prod = prod.multiply(curr).multiply(next);
      }
      prev = curr;
      curr = next;
    }
    return prod;
  }

  /**
   * Construct the triangle for a given recurrence parameter.
   * @param a coefficient of the second preceding term
   */
  protected A174410(final int a) {
    super(0, (n, k) -> product(n, k, a));
  }

  /** Construct the sequence. */
  public A174410() {
    this(2);
  }
}
