package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007599 a(n+1) = a(n)+a(a(a(..(n-1)..))), depth [ n/2 ].
 * @author Sean A. Irvine
 */
public class A007599 extends CachedSequence {

  /** Construct the sequence. */
  public A007599() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 1) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    int a = n - 2;
    for (int k = 0; k < n / 2; ++k) {
      a = a(a).intValueExact();
    }
    return a(n - 1).add(a);
  }
}
