package irvine.oeis.a062;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A062187 a(n+1) = a(n) - a(floor(n/2)), with a(0)=0, a(1)=1.
 * @author Sean A. Irvine
 */
public class A062187 extends CachedSequence {

  /** Construct the sequence. */
  public A062187() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n <= 1 ? Z.valueOf(n) : a(n - 1).subtract(a((n - 1) / 2));
  }
}
