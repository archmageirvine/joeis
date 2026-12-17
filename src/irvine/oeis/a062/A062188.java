package irvine.oeis.a062;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A062188 a(n+1) = a(n) + a(floor(n/2)), with a(0)=0, a(1)=1.
 * @author Sean A. Irvine
 */
public class A062188 extends CachedSequence {

  private int mNext = 0;

  /** Construct the sequence. */
  public A062188() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    while (mNext < n) {
      a(mNext);
    }
    mNext = n + 1;
    return n <= 1 ? Z.valueOf(n) : a(n - 1).add(a((n - 1) / 2));
  }
}
