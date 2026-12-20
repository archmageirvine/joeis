package irvine.oeis.a062;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A062039 a(0) = 1; a(n+1) = a(n) - n if a(n) &gt; n, otherwise a(n+1) = a(n) + a(a(n)).
 * @author Sean A. Irvine
 */
public class A062039 extends CachedSequence {

  /** Construct the sequence. */
  public A062039() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    final int a = a(n - 1).intValueExact();
    return a >= n ? Z.valueOf(a - n + 1) : a(a).add(a);
  }
}
