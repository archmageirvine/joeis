package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A140965 Smallest multiple of n with a number of divisors &gt;= n.
 * @author Gregory Morse
 */
public class A140965 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    Z k = Z.valueOf(++mN);
    while (Functions.SIGMA0.z(k).compareTo(mN) < 0) {
      k = k.add(mN);
    }
    return k;
  }
}
