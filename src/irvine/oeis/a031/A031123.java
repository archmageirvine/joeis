package irvine.oeis.a031;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A031123 Expansion of Sum_{m&gt;=1} z^(m^2)/(1-z^((m+1)^2)).
 * @author Sean A. Irvine
 */
public class A031123 extends Sequence0 {

  protected int mN = -1;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (long k = 1; k * k <= mN; ++k) {
      if ((mN - k * k) % ((k + 1) * (k + 1)) == 0) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
