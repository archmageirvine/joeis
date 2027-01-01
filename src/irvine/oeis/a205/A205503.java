package irvine.oeis.a205;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A205503 G.f.: exp( Sum_{n&gt;=1} x^n/n * exp( Sum_{k&gt;=1} binomial(2*n*k,n*k)*x^(n*k)/k ) ).
 * @author Gregory Morse
 */
public class A205503 extends FromLogDerivative {

  protected A205503(final int divisor) {
    super(new LambdaSequence(1, n -> {
      Z sum = Z.ZERO;
      for (long d = 1; d <= n; ++d) {
        if (n % d == 0) {
          final int m = Math.toIntExact(n / d);
          final Z[] a = new Z[m];
          a[0] = Z.ONE;
          for (int j = 1; j < m; ++j) {
            Z t = Z.ZERO;
            for (int k = 1; k <= j; ++k) {
              t = t.add(Functions.BINOMIAL.z(2 * d * k, d * k).multiply(a[j - k]));
            }
            a[j] = t.divide((long) j * divisor);
          }
          sum = sum.add(a[m - 1].multiply(m));
        }
      }
      return sum;
    }));
  }

  /** Construct the sequence. */
  public A205503() {
    this(1);
  }
}
