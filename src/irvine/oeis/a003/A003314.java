package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A003314 Binary entropy function: a(1 + 1)=0; for n &gt; 1, a(n + 1) = n + min { a(k + 1)+a(n-k + 1) : 1 &lt;= k &lt;= n-1 }.
 * @author Sean A. Irvine
 */
public class A003314 extends CachedSequence {

  /** Construct the sequence. */
  public A003314() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ZERO;
    }
    return a((n + 1) / 2).add(a(n - (n + 1) / 2 + 1)).add(n + 1);
  }
}
