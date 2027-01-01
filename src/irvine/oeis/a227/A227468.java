package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A227468 G.f.: exp( Sum_{n&gt;=1} x^n/n * Sum_{k=0..n} binomial(n^3, n^2*k) * x^k ).
 * @author Gregory Morse
 */
public class A227468 extends FromLogDerivative {

  /** Construct the sequence. */
  public A227468() {
    super(new LambdaSequence(1, n -> {
      Q sum = Q.ZERO;
      for (long j = (n + 1) / 2; j <= n; ++j) {
        final long k = n - j;
        sum = sum.add(new Q(Functions.BINOMIAL.z(j * j * j, j * j * k), j));
      }
      final Q result = sum.multiply(n);
      assert result.isInteger();
      return result.num();
    }));
  }
}
