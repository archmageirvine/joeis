package irvine.oeis.a058;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A058374 a(1) = 1; a(n+1) = sum{k=1 to n}[a(k)^a(n+1-k)].
 * @author Sean A. Irvine
 */
public class A058374 extends CachedSequence {

  /** Construct the sequence. */
  public A058374() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    return Integers.SINGLETON.sum(0, n - 1, k -> a(k + 1).pow(a(n - k)));
  }
}
