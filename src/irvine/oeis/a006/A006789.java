package irvine.oeis.a006;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A006789 Bessel numbers: the number of nonoverlapping partitions of an n-set into equivalence classes.
 * @author Sean A. Irvine
 */
public class A006789 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mB = new ArrayList<>();

  @Override
  public Z next() {
    // B = (x/(1-x))^2 A(x/(1-x)) and A = 1/(1-x) + A*B.
    final int n = mA.size();
    Z b = Z.ZERO;
    for (int k = 0; k + 1 < n; ++k) {
      b = b.add(Binomial.binomial(n - 1, k + 1).multiply(mA.get(k)));
    }
    mB.add(b);
    Z sum = Z.ONE;
    for (int j = 2; j <= n; ++j) {
      sum = sum.add(mB.get(j).multiply(mA.get(n - j)));
    }
    mA.add(sum);
    return sum;
  }
}
