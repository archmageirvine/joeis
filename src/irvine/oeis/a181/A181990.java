package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A181990 a(n) = Sum_{0 &lt;= k &lt;= m &lt; p} (binomial(m, k)^(p-1))/p, where p is the n-th prime.
 * @author Gregory Morse
 */
public class A181990 extends LambdaSequence {

  /** Construct the sequence. */
  public A181990() {
    super(2, n -> {
      final Z p = Functions.PRIME.z(n);
      final Q value = Rationals.SINGLETON.sum(0, p.subtract(1).longValueExact(), m -> Rationals.SINGLETON.sum(0, m,
        k -> new Q(Functions.BINOMIAL.z(Z.valueOf(m), Z.valueOf(k))).pow(p.subtract(1).longValueExact()))
        .divide(p));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
