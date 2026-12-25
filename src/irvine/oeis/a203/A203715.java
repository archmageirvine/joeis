package irvine.oeis.a203;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A203715 E.g.f.: Sum_{n&gt;=1} log((1 + exp(2*x^n))/2).
 * @author Gregory Morse
 */
public class A203715 extends Sequence1 {

  private long mN = 0;

  private static Q coefficient(final long n) {
    if (n == 1) {
      return Q.ONE;
    }
    if ((n & 1) != 0) {
      return Q.ZERO;
    }
    // log((1+exp(2*x))/2) = x + log(cosh(x)).
    final Z p = Z.ONE.shiftLeft(n);
    return Functions.BERNOULLI.q(n).multiply(p.multiply(p.subtract(1)))
      .divide(Functions.FACTORIAL.z(n).multiply(n));
  }

  @Override
  public Z next() {
    Q sum = Q.ZERO;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      sum = sum.add(coefficient(d.longValueExact()));
    }
    final Q value = sum.multiply(Functions.FACTORIAL.z(mN));
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral series coefficient");
    }
    return value.num();
  }
}
