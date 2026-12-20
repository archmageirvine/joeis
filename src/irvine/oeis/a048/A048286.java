package irvine.oeis.a048;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A048286 Eigensequence of a sequence transformation.
 * @author Sean A. Irvine
 */
public class A048286 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    // Extract the coefficient of (1+x)/(1-x) * A(x/(1-x)^2),
    // omitting the diagonal term.
    final int n = mA.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 0; k < n; ++k) {
      final Z c = Binomial.binomial(n + k, n - k).add(Binomial.binomial(n + k - 1, n - k - 1));
      sum = sum.add(mA.get(k).multiply(c));
    }
    mA.add(sum);
    return sum;
  }
}
