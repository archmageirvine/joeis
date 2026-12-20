package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006166 a(0)=0, a(1)=a(2)=1; for n &gt;= 1, a(3n+2) = 2a(n+1) + a(n), a(3n+1) = a(n+1) + 2a(n), a(3n) = 3a(n).
 * @author Sean A. Irvine
 */
public class A006166 extends CachedSequence {

  /** Construct the sequence. */
  public A006166() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    switch (n) {
      case 0:
        return Z.ZERO;
      case 1:
      case 2:
        return Z.ONE;
      default:
        final int m = n / 3;
        switch (n % 3) {
          case 0:
            return a(m).multiply(3);
          case 1:
            return a(m + 1).add(a(m).multiply2());
          default:
            return a(m + 1).multiply(2).add(a(m));
        }
    }
  }
}
