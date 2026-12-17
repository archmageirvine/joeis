package irvine.oeis.a004;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000699;

/**
 * A004300 Number of symmetric irreducible diagrams with 2n nodes.
 * @author Sean A. Irvine
 */
public class A004300 extends CachedSequence {

  /** Construct the sequence. */
  public A004300() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.NEG_ONE;
    }
    if (n <= 2) {
      return Z.ONE;
    }
    Z t = Z.ZERO;
    for (int k = 1; k <= n - 2; ++k) {
      t = t.add(a(k).multiply(a(n - k)));
    }
    final Sequence s = new A000699().skip(1);
    for (int k = 1; k <= n / 2; ++k) {
      t = t.add(a(n - 2L * k).multiply(s.next()).multiply(2L * n - 4L * k - 1));
    }
    return t;
  }
}
