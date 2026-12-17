package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a053.A053767;

/**
 * A402858 Smallest k &gt;= 1 such that the sum of the first k composite numbers is divisible by n.
 * @author Sean A. Irvine
 */
public class A402858 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    final Sequence s = new A053767().skip();
    long k = 1;
    while (s.next().mod(mN) != 0) {
      ++k;
    }
    return Z.valueOf(k);
  }
}
