package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007379 Earliest sequence with a(a(n)) = 4n.
 * @author Sean A. Irvine
 */
public class A007379 extends CachedSequence {

  /** Construct the sequence. */
  public A007379() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    switch (n & 7) {
      case 0:
        return n == 0 ? Z.ZERO : a(2 * (n / 8)).multiply(4);
      case 1:
        return Z.valueOf(n + 1);
      case 2:
        return Z.valueOf(4L * (n - 2) + 4);
      case 3:
        return Z.valueOf(n + 2);
      case 4:
        return a(n / 4).multiply(4);
      case 5:
        return Z.valueOf(4L * (n - 5) + 12);
      case 6:
        return Z.valueOf(n + 1);
      default: // 7
        return Z.valueOf(4L * (n - 7) + 24);
    }
  }
}
