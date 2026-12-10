package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402750 Numbers that become larger when turned upside down.
 * @author Sean A. Irvine
 */
public class A402750 extends Sequence1 {

  private static final char[] DIGITS_F = {'0', '1', '9', '8', '6'};
  private static final char[] DIGITS_R = {'0', '1', '6', '8', '9'};
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      if (++mN % 5 == 0) {
        ++mN;
      }
      final StringBuilder sbR = new StringBuilder();
      final StringBuilder sbF = new StringBuilder();
      long m = mN;
      while (m != 0) {
        final int r = (int) (m % 5);
        sbF.append(DIGITS_F[r]);
        sbR.append(DIGITS_R[r]);
        m /= 5;
      }
      if (sbR.reverse().compareTo(sbF) < 0) {
        return new Z(sbR);
      }
    }
  }
}
