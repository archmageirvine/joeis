package irvine.oeis.a087;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087670 The first integer in the sequence defined by b(0)=(2n+1)/n and b(k+1)=b(k)*floor(b(k)) for k&gt;=0.
 * @author Sean A. Irvine
 */
public class A087670 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    Q b = new Q(2 * ++mN + 1, mN);
    while (!b.isInteger()) {
      b = b.multiply(b.floor());
    }
    return b.toZ();
  }
}
