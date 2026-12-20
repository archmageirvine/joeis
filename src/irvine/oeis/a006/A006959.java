package irvine.oeis.a006;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A006959 Number of labeled M-type rooted trees on n nodes.
 * @author Sean A. Irvine
 */
public class A006959 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mB = new ArrayList<>();

  {
    mA.add(Z.ZERO);
    mB.add(Z.ONE);
  }

  @Override
  public Z next() {
    // B = exp(x+A) = 1 + (2+log(1-x))*A. Use B' = (1+A')*B
    // to compute the part of b(n) that does not contain a(n).
    final int n = mA.size();
    Z sum = mB.get(n - 1);
    Z correction = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n - 1, k - 1).multiply(mA.get(k)).multiply(mB.get(n - k)));
      correction = correction.add(Binomial.binomial(n, k).multiply(mA.get(k)).multiply(Functions.FACTORIAL.z(n - k - 1)));
    }
    final Z t = sum.add(correction);
    mA.add(t);
    mB.add(sum.add(t));
    return t;
  }
}
