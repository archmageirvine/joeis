package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A174387 Triangle T(n, k) = c(n, q)/c(k, q) if k &lt;= floor(n/2), otherwise c(n, q)/c(n-k, q), where c(n, q) = Product_{j=1..n} (1 - q^j) and q = 2, read by rows.
 * @author Gregory Morse
 */
public class A174387 extends LambdaTriangle {

  /** Construct the sequence. */
  public A174387() {
    this(2);
  }

  /**
   * Choose the q-Pochhammer parameter.
   * @param q integer parameter
   */
  protected A174387(final int q) {
    this(new CachedSequence(0, Integer.class, (self, n) -> n == 0 ? Z.ONE
      : self.a(n - 1).multiply(Z.ONE.subtract(Z.valueOf(q).pow(n)))));
  }

  private A174387(final CachedSequence products) {
    super(0, (n, k) -> products.a(n).divide(products.a(Math.max(k, n - k))));
  }
}
