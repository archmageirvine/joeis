package irvine.oeis.a000;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A000395 6th power of rooted tree enumerator; number of linear forests of 6 rooted trees.
 * @author Sean A. Irvine
 */
public class A000395 extends A000081 {

  private final Series<Z> mGf = SeriesRing.SZ.pow(rootedTrees(), 6);

  {
    setOffset(6);
    super.next();
    super.next();
    super.next();
    super.next();
    super.next();
    super.next();
  }

  @Override
  public Z next() {
    final int n = size();
    super.next();
    return mGf.coeff(n);
  }
}
