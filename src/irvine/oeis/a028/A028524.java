package irvine.oeis.a028;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.a000.A000700;

/**
 * A028524 Character of extremal vertex operator algebra of rank 15.
 * @author Sean A. Irvine
 */
public class A028524 extends A000700 {

  private final Series<Z> mGf = A028526.character(30);
  private int mN = -1;

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    return mGf.coeff(n);
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
