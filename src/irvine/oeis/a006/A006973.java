package irvine.oeis.a006;

import java.util.ArrayList;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A006973 Dimensions of representations by Witt vectors.
 * @author Sean A. Irvine
 */
public class A006973 extends Sequence1 {

  private final ArrayList<Q> mC = new ArrayList<>();

  @Override
  public Z next() {
    // Take the logarithmic derivative of exp(-x)/(1-x) = Product(1+c(k)*x^k, k>=1).
    final int n = mC.size() + 1;
    Q sum = n == 1 ? Q.ZERO : Q.ONE;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValue();
      if (k < n) {
        final Q t = mC.get(k - 1).pow(n / k).multiply(k);
        sum = ((n / k) & 1) == 0 ? sum.add(t) : sum.subtract(t);
      }
    }
    mC.add(sum.divide(n));
    return sum.multiply(Functions.FACTORIAL.z(n - 1)).toZ();
  }
}
