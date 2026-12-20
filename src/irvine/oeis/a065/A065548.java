package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A065548 a(1) = 1 and, for n &gt; 0, a(2*n) = sum{a(i) | 0 &lt; i &lt;= n}, a(2*n+1) = a(n)^2.
 * @author Sean A. Irvine
 */
public class A065548 extends CachedSequence {

  /** Construct the sequence. */
  public A065548() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    } else if ((n & 1) == 0) {
      return n == 2 ? Z.ONE : a(n - 2).add(a(n / 2));
    } else {
      return a((n - 1) / 2).square();
    }
  }
}
