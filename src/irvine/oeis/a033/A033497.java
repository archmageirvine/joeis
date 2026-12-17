package irvine.oeis.a033;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033497 a(n) = 2*a(n-1) + a(floor(n/2)), with a(1) = 1, a(2) = 2, a(3) = 4.
 * @author Sean A. Irvine
 */
public class A033497 extends CachedSequence {

  private static final Z[] INITIAL = {Z.ONE, Z.TWO, Z.FOUR};

  /** Construct the sequence. */
  public A033497() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int j = values().size() + getOffset(); j < n; ++j) {
      a(j);
    }
    return n <= INITIAL.length ? INITIAL[n - 1] : a(n - 1).multiply2().add(a(n / 2));
  }
}
