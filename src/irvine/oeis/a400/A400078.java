package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400078 allocated for Tu\u011fba Co\u015fkun.
 * @author Sean A. Irvine
 */
public class A400078 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z b = Z.ONE;
    for (long k = 2; k <= mN; ++k) {
      b = b.add(b.mod(mN));
    }
    return b;
  }
}
