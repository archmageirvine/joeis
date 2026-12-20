package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A064657 a(n) = a(|n - a(n-3)|) + a(|n - a(n-4)|) for n &gt; 3, a(n)=1 otherwise.
 * @author Sean A. Irvine
 */
public class A064657 extends CachedSequence {

  /** Construct the sequence. */
  public A064657() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 3) {
      return Z.ONE;
    }
    if (n > 866) {
      return null;
    }
    return a(Math.abs(n - a(n - 3).intValueExact())).add(a(Math.abs(n - a(n - 4).intValueExact())));
  }
}
