package irvine.oeis.a087;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087781 Number of non-congruent solutions to x^2 - x - 1 == 0 mod n.
 * @author Sean A. Irvine
 */
public class A087781 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    Z prod = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      if (Z.FIVE.equals(p) && e != 1) {
        return Z.ZERO;
      }
      final long r = p.mod(5);
      if (r == 1 || r == 4) {
        prod = prod.multiply2();
      } else if (!Z.FIVE.equals(p)) {
        return Z.ZERO;
      }
    }
    return prod;
  }
}
