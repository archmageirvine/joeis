package irvine.oeis.a000;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A000343 5th power of rooted tree enumerator; number of linear forests of 5 rooted trees.
 * @author Sean A. Irvine
 */
public class A000343 extends A000081 {

  private final Series<Z> mGf = SeriesRing.SZ.pow(rootedTrees(), 5);

  {
    setOffset(5);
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
