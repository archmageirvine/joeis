package irvine.oeis.a028;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.a000.A000700;

/**
 * A028537 Character of extremal vertex operator algebra of rank 16.
 * @author Sean A. Irvine
 */
public class A028537 extends A000700 {

  private Series<Z> mGf;
  private int mN = -1;

  protected int twiceRank() {
    return 32;
  }

  protected int q3() {
    return 240;
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    if (mGf == null) {
      mGf = A028526.character(twiceRank());
    }
    return mGf.coeff(n);
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
