package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005942 a(2n) = a(n) + a(n+1), a(2n+1) = 2a(n+1), if n &gt;= 2.
 * @author Sean A. Irvine
 */
public class A005942 extends CachedSequence {

  private static final Z[] INITIAL = {Z.ONE, Z.TWO, Z.FOUR, Z.SIX};

  /** Construct the sequence. */
  public A005942() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < 4) {
      return INITIAL[n];
    }
    return (n & 1) == 0 ? a(n / 2).add(a(n / 2 + 1)) : a((n + 1) / 2).multiply2();
  }
}
