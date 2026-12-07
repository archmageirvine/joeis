package irvine.oeis.a087;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A087675 Consider recurrence b(0) = (2n+1)/2, b(n) = b(0)*floor(b(n-1)); sequence gives first integer reached.
 * @author Sean A. Irvine
 */
public class A087675 extends Sequence2 {

  private long mN = 1;

  @Override
  public Z next() {
    final Q b0 = new Q(2 * ++mN + 1, 2);
    Q b = b0;
    while (!b.isInteger()) {
      b = b0.multiply(b.floor());
    }
    return b.toZ();
  }
}
