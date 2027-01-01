package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403000 Number of n-digit base-10 palindromes divisible by 11.
 * @author Sean A. Irvine
 */
public class A403000 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if ((++mN & 1) == 0) {
      return Z.TEN.pow(mN / 2 - 1).multiply(9);
    } else {
      return Z.TEN.pow((mN - 1) / 2).multiply(9).add(Z.NEG_ONE.pow((mN - 1) / 2).multiply2()).divide(11);
    }
  }
}

