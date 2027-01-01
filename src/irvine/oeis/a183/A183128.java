package irvine.oeis.a183;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A183128 G.f.: A(x) = exp( Sum_{n&gt;=1} [Sum_{k&gt;=0} C(n+k-1,k)^(k^2+1)*x^k]*x^n/n ).
 * @author Gregory Morse
 */
public class A183128 extends FromLogDerivative {

  /** Construct the sequence. */
  public A183128() {
    super(new LambdaSequence(1, n -> {
      Q sum = Q.ZERO;
      for (long j = 1; j <= n; ++j) {
        final long k = n - j;
        sum = sum.add(new Q(Functions.BINOMIAL.z(n - 1, k).pow(k * k + 1), j));
      }
      final Q result = sum.multiply(n);
      assert result.isInteger();
      return result.num();
    }));
  }
}
