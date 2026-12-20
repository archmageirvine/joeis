package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005229 a(1) = a(2) = 1; for n &gt; 2, a(n) = a(a(n-2)) + a(n - a(n-2)).
 * @author Sean A. Irvine
 */
public class A005229 extends CachedSequence {

  /** Construct the sequence. */
  public A005229() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.ONE;
    }
    final int v = a(n - 2).intValueExact();
    return a(v).add(a(n - v));
  }
}
