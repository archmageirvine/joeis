package irvine.oeis.a033;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033489 a(1) = 1, a(n) = 2*a(n-1) + a([n/2]).
 * @author Sean A. Irvine
 */
public class A033489 extends CachedSequence {

  /** Construct the sequence. */
  public A033489() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 1 ? Z.ONE : a(n - 1).multiply2().add(a(n / 2));
  }
}
