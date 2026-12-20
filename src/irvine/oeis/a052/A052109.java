package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A052109 a(1)=1, a(n)=a(n-a(1))+a(n-a(2))+a(n-a(3))+....a(n-a(n-1)) for n&gt;1, with convention that a(i)=0 for i&lt;=0.
 * @author Sean A. Irvine
 */
public class A052109 extends CachedSequence {

  /** Construct the sequence. */
  public A052109() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    if (n == 1) {
      return Z.ONE;
    }
    final Z zn = Z.valueOf(n);
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      final Z t = zn.subtract(a(k));
      if (t.signum() > 0) {
        sum = sum.add(a(t.intValueExact()));
      }
    }
    return sum;
  }
}
