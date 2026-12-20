package irvine.oeis.a051;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A051293 Number of nonempty subsets of {1,2,3,...,n} whose elements have an integer average.
 * @author Sean A. Irvine
 */
public class A051293 extends Sequence1 {

  private long mN = 0;
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      if (d.isOdd()) {
        sum = sum.add(Functions.PHI.z(d).shiftLeft(mN / d.longValue()));
      }
    }
    mSum = mSum.add(sum.divide(mN)).subtract(1);
    return mSum;
  }
}
