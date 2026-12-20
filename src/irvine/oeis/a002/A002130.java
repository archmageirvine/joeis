package irvine.oeis.a002;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A002130 Generalized sum of divisors function.
 * @author Sean A. Irvine
 */
public class A002130 extends Sequence3 {

  private final List<Z> mT = new ArrayList<>(List.of(Z.ZERO));

  @Override
  public Z next() {
    // [x^d] x/(1+x)^2 = (-1)^(d-1)*d; the square gives (-1)^d*binomial(d+1,3).
    final int n = Math.max(3, mT.size() + 1);
    while (mT.size() < n) {
      mT.add(Integers.SINGLETON.sumdiv(mT.size(), d -> Z.valueOf((d & 1) == 1 ? d : -d)));
    }
    Z sum = Integers.SINGLETON.sumdiv(n, d -> Binomial.binomial(d + 1, 3).multiply((d & 1) == 1 ? 1 : -1));
    for (int k = 1; k < n; ++k) {
      sum = sum.add(mT.get(k).multiply(mT.get(n - k)));
    }
    return sum.divide2();
  }
}
