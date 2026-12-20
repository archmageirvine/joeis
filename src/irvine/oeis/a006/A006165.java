package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006165 a(1 + 1) = a(2 + 1) = 1; thereafter a(2n+1 + 1) = a(n+1 + 1) + a(n + 1), a(2n + 1) = 2a(n).
 * @author Sean A. Irvine
 */
public class A006165 extends CachedSequence {

  /** Construct the sequence. */
  public A006165() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n < 2) {
      return Z.ONE;
    }
    return (n & 1) == 1 ? a(n / 2 + 1).multiply(2) : a(n / 2 + 1).add(a(n / 2));
  }
}
