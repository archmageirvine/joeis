package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A038135 Pseudo Q-numbers.
 * @author Sean A. Irvine
 */
public class A038135 extends CachedSequence {

  /** Construct the sequence. */
  public A038135() {
    super(0);
  }

  private Z term(final int n, final int lag) {
    final int k = Math.abs(n - a(n - lag).intValueExact());
    return k > n ? Z.ZERO : a(k);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    } else if (n < 4) {
      return Z.ONE;
    } else {
      return term(n, 1).add(term(n, 2)).add(term(n, 3));
    }
  }
}
