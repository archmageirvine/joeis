package irvine.oeis.a199;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.NonlinearExponentialSequence;

/**
 * A199102 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n/n * Sum_{k=0..n} C(n,k)*A(x^(n+k)) ).
 * @author Gregory Morse
 */
public class A199102 extends NonlinearExponentialSequence {

  /** Construct the sequence. */
  public A199102() {
    super(0, (k, b) -> new AbstractInfiniteSeries<Z>() {
      @Override
      public Z coeff(final long n) {
        if (n == 0) {
          return Z.TWO.pow(k);
        }
        Z sum = Z.ZERO;
        for (long j = 0; j <= Math.min(k, n - k); ++j) {
          if (n % (k + j) == 0) {
            sum = sum.add(Binomial.binomial(k, j).multiply(b.coeff(n / (k + j))));
          }
        }
        return sum;
      }
    });
  }
}
