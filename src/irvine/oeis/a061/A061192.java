package irvine.oeis.a061;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A061192 a(1) = 1; a(n+1) = a(1) +(a(2) +(a(3) +...(a(n-1) +a(n)^2)^2...)^2)^2.
 * @author Sean A. Irvine
 */
public class A061192 extends CachedSequence {

  /** Construct the sequence. */
  public A061192() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z t = Z.ZERO;
    for (int k = n - 1; k > 1; --k) {
      t = t.add(a(k)).square();
    }
    return t.add(1);
  }
}
