package irvine.oeis.a036;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.a000.A000598;

/**
 * A036996 Number of isomers of alkyl homologs of adamantane with n carbon atoms.
 * @author Sean A. Irvine
 */
public class A036996 extends A000598 {

  private static final SeriesRing<Z> SERIES = SeriesRing.SZ;
  private final Series<Z> mGf = alkylSeries();
  private final Series<Z> mG2 = SERIES.substitute(mGf, 2);
  private final Series<Z> mA = SERIES.pow(mGf, 16);
  private final Series<Z> mB = SERIES.pow(mG2, 8);
  private final Series<Z> mC = SERIES.multiply(mGf, SERIES.pow(SERIES.substitute(mGf, 3), 5));
  private final Series<Z> mD = SERIES.multiply(SERIES.pow(mGf, 4), SERIES.pow(mG2, 6));
  private final Series<Z> mE = SERIES.pow(SERIES.substitute(mGf, 4), 4);

  @Override
  public Z next() {
    super.next();
    return mA.coeff(mN).add(mB.coeff(mN).multiply(3)).add(mC.coeff(mN).multiply(8))
      .add(mD.coeff(mN).multiply(6)).add(mE.coeff(mN).multiply(6)).divide(24);
  }
}
