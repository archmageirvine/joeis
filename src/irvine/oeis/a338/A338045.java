package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A338045 G.f.: Sum_{k&gt;=0} x^(2^k) / (1 - x^(2^k))^3.
 * @author Georg Fischer
 */
public class A338045 extends CachedSequence {

  // a(2*n) = a(n) + n*(2*n + 1), a(2*n+1) = (n + 1)*(2*n+1).

  /** Construct the sequence. */
  public A338045() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    final int half = n / 2;
    return n == 0 ? Z.ONE : (((n & 1) == 0) ? a(half).add(half * (2L * half + 1)) : Z.valueOf(half + 1).multiply(2 * half + 1));
  }
}
