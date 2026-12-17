package irvine.oeis.a022;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A022905 a(n) = M(n) + m(n) for n &gt;= 2, where M(n) = max{ a(i) + a(n-i): i = 1..n-1 }, m(n) = min{ a(i) + a(n-i): i = 1..n-1 }.
 * @author Sean A. Irvine
 */
public class A022905 extends CachedSequence {

  /** Construct the sequence. */
  public A022905() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    return a(n).add(1).add(a((n + 1) / 2)).add(a(n / 2 + 1));
  }
}
