package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005374 Hofstadter H-sequence: a(n) = n - a(a(a(n-1))).
 * @author Sean A. Irvine
 */
public class A005374 extends CachedSequence {

  /** Construct the sequence. */
  public A005374() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 0 ? Z.ZERO : Z.valueOf(n - a(a(a(n - 1).intValueExact()).intValueExact()).intValueExact());
  }
}
