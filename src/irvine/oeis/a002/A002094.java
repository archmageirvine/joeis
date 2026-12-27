package irvine.oeis.a002;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.a000.A000642;

/**
 * A002094 Number of unlabeled connected loop-less graphs on n nodes containing exactly one cycle (of length at least 2) and with all nodes of degree &lt;= 4.
 * @author Sean A. Irvine
 */
public class A002094 extends A000642 {

  {
    super.next();
  }

  private final Series<Z> mRings = alkylRings(true);

  @Override
  public Z next() {
    super.next();
    return mRings.coeff(mN);
  }
}
