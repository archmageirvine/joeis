package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a046.A046118;

/**
 * A275681 Table read by rows: list of sexy prime triples (p, p+6, p+12) such that p+18 is composite.
 * @author Gregory Morse
 */
public class A275681 extends Sequence1 {

  private final A046118 mStarts = new A046118();
  private Z mP;
  private int mK = 2;

  @Override
  public Z next() {
    if (++mK == 3) {
      mK = 0;
      mP = mStarts.next();
    }
    return mP.add(6L * mK);
  }
}
