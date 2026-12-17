package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A002517 Earliest sequence with a(a(n))=3n.
 * @author Sean A. Irvine
 */
public class A002517 extends CachedSequence {

  /** Construct the sequence. */
  public A002517() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    switch (n % 3) {
    case 0:
      return n == 0 ? Z.ZERO : a(n / 3).multiply(3);
    case 1:
      return Z.valueOf(n + 1);
    default: /* 2 */
      return Z.valueOf(3L * (n - 1));
    }
  }
}
