package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005257 Number of weighted voting procedures.
 * @author Sean A. Irvine
 */
public class A005257 extends CachedSequence {

  // Using conjectured formulas of Layman

  /** Construct the sequence. */
  public A005257() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int j = values().size() + getOffset(); j < n; ++j) {
      a(j);
    }
    if (n == 1) {
      return Z.TWO;
    }
    if (n == 2) {
      return Z.THREE;
    }
    if (n == 3) {
      return Z.FIVE;
    }
    if ((n & 1) == 0) {
      return a(n - 1).multiply(3).subtract(a(n - 2).multiply2());
    } else {
      return a(n - 1).add(a(n - 2).multiply2()).subtract(a((n - 1) / 2 - 1));
    }
  }
}
