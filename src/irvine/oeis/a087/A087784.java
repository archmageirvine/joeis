package irvine.oeis.a087;

import irvine.factor.factor.Jaguar;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087784 Number of solutions to x^2 + y^2 + z^2 = 1 mod n.
 * @author Sean A. Irvine
 */
public class A087784 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    Q prod = Q.ONE;
    for (final Z p : Jaguar.factor(++mN).toZArray()) {
      final long m = p.mod(4);
      if (m == 1) {
        prod = prod.multiply(new Q(p.add(1), p));
      } else if (m == 3) {
        prod = prod.multiply(new Q(p.subtract(1), p));
      }
    }
    return prod.multiply(mN).multiply(mN).multiply((mN & 3) == 0 ? new Q(3, 2) : Q.ONE).toZ();
  }
}
