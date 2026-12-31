package irvine.oeis.a088;

import irvine.math.z.Z;

/**
 * A088045 Smallest k such that A088044(k) = n, or 0 if no such k exists.
 * @author Sean A. Irvine
 */
public class A088045 extends A088044 {

  private long mN = 0;
  private long mM = 1;
  private Z mA = super.next();

  @Override
  public Z next() {
    ++mN;
    while (mA.compareTo(mN) < 0) {
      mA = super.next();
      ++mM;
    }
    return mA.equals(mN) ? Z.valueOf(mM) : Z.ZERO;
  }
}
