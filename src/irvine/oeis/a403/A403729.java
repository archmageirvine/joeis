package irvine.oeis.a403;

import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * A403729 Antidiagonal sums of the array A403728.
 * @author Sean A. Irvine
 */
public class A403729 extends A403728 {

  private long mN = 0;

  @Override
  public Z next() {
    return Integers.SINGLETON.sum(1, ++mN, k -> super.next());
  }
}
