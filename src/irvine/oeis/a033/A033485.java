package irvine.oeis.a033;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033485 a(n) = a(n-1) + a(floor(n/2)), a(1) = 1.
 * @author Sean A. Irvine
 */
public class A033485 extends CachedSequence {

  /** Construct the sequence. */
  public A033485() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 1 ? Z.ONE : a(n - 1).add(a(n / 2));
  }
}
