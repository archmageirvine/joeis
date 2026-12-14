package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402860 allocated for Tu\u011fba Co\u015fkun.
 * @author Sean A. Irvine
 */
public class A402860 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    long t = 0;
    while (Binomial.binomial(t + 5, 5).compareTo(n) <= 0) {
      ++t;
    }
    return n.subtract(Binomial.binomial(t + 4, 5)).shiftLeft(t)
      .add(Integers.SINGLETON.sum(0, t - 1, k -> Functions.BINOMIAL.z(k + 4, 4).shiftLeft(k)));
  }
}
