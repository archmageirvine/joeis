package irvine.oeis.a036;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.a000.A000598;

/**
 * A036671 Number of isomers C_n H_{2n} without double bonds.
 * @author Sean A. Irvine
 */
public class A036671 extends A000598 {

  /** Construct the sequence. */
  public A036671() {
    super(1);
  }

  private final Series<Z> mRings = alkylRings(false);

  @Override
  public Z next() {
    super.next();
    return mRings.coeff(mN + 1);
  }
}
