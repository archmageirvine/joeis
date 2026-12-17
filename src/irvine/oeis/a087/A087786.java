package irvine.oeis.a087;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087786 a(n) = number of solutions to x^3 - y^3 == 0 (mod n).
 * @author Sean A. Irvine
 */
public class A087786 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    Z prod = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      final Z s = Integers.SINGLETON.sum(0, (e - 1) / 3, i -> p.subtract(1).multiply(p.pow(e + i - 1)).multiply(p.mod(3) == 1 || (p.equals(Z.THREE) && 3 * i < e - 1) ? 3 : 1));
      prod = prod.multiply(p.pow(2 * (2L * e / 3)).add(s));
    }
    return prod;
  }
}

