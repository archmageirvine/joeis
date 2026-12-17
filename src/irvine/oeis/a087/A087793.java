package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087793 Least k such that S^k(n)=n^2 where S(x)=n*ceiling(sqrt(x)).
 * @author Sean A. Irvine
 */
public class A087793 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Z n2 = Z.valueOf(++mN).square();
    Z z = Z.ONE;
    long k = 0;
    while (z.subtract(n2).abs().signum() > 0) {
      z = Functions.CEIL_SQRT.z(z).multiply(mN);
      ++k;
    }
    return Z.valueOf(k);
  }
}

