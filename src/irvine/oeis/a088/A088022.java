package irvine.oeis.a088;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A088022 a(n) = floor(sum_{k&gt;=0} k^n /(k!)^3); related to generalized Bell numbers.
 * @author Sean A. Irvine
 */
public class A088022 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        Z sum = Z.ZERO;
        long k = -1;
        while (true) {
          final Z t = CR.valueOf(++k).pow(mN).divide(Functions.FACTORIAL.z(k).pow(3)).getApprox(precision);
          if (k > 0 && t.isZero()) {
            return sum;
          }
          sum = sum.add(t);
        }
      }
    }.floor();
  }
}
