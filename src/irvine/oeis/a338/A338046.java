package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A338046 G.f.: Sum_{k&gt;=0} x^(2^k) / (1 - x^(2^k))^4.
 * @author Georg Fischer
 */
public class A338046 extends CachedSequence {

  // a(2*n) = a(n) + A002492(n), a(2*n+1) = A000447(n+1).
  // a(2*n) = a(n) + 2*n*(n+1)*(2*n+1)/3, a(2*n+1) = (n + 1)*(4*(n+1)^2 - 1)/3.

  /** Construct the sequence. */
  public A338046() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    final int half = n / 2;
    return n == 0 ? Z.ONE : (((n & 1) == 0)
      ? a(half).add(Z.valueOf(2 * half).multiply(half + 1).multiply(2 * half + 1).divide(3))
      : Z.valueOf(half + 1).multiply(4L * (half + 1) * (half + 1) - 1).divide(3));
  }
}
