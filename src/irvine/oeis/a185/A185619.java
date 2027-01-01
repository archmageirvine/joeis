package irvine.oeis.a185;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A185619 G.f.: exp( Sum_{n&gt;=1} (x^n/n)*Sum_{k=0..n} C(3n,3k)*x^k ).
 * @author Gregory Morse
 */
public class A185619 extends FromLogDerivative {

  /** Construct the sequence. */
  public A185619() {
    super(new LambdaSequence(1, n -> {
      Q sum = Q.ZERO;
      for (long j = (n + 1) / 2; j <= n; ++j) {
        final long k = n - j;
        sum = sum.add(new Q(Functions.BINOMIAL.z(3 * j, 3 * k), j));
      }
      final Q result = sum.multiply(n);
      assert result.isInteger();
      return result.num();
    }));
  }
}
