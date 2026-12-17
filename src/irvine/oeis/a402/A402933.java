package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.Collections;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402933 Minimum number of roots to remove from the set of all complex roots of unity of order at most n so that the remaining roots sum to zero.
 * @author Sean A. Irvine
 */
public class A402933 extends Sequence1 {

  private final ArrayList<Integer> mPositive = new ArrayList<>();
  private final ArrayList<Integer> mNegative = new ArrayList<>();
  private int mN = 0;
  private int mPull = 0;

  @Override
  public Z next() {
    final int mu = Functions.MOBIUS.i(++mN);
    final int phi = Functions.PHI.i(mN);
    if (mu > 0) {
      mPositive.add(phi);
    } else if (mu < 0) {
      mNegative.add(phi);
    }
    mPull += mu;
    final ArrayList<Integer> prices = mPull > 0 ? mPositive : mNegative;
    Collections.sort(prices);
    Z sum = Z.ZERO;
    for (int k = 0; k < Math.abs(mPull); ++k) {
      sum = sum.add(Z.valueOf(prices.get(k)));
    }
    return sum;
  }
}
