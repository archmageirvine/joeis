package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326430 E.g.f.: exp(-1) * Sum_{n&gt;=0} (exp(n*x) + x)^n / n!.
 * @author Gregory Morse
 */
public class A326430 extends LambdaSequence {

  /** Construct the sequence. */
  public A326430() {
    super(0, n -> {
      // For j factors of x, the remaining moment is E[(X(X+j))^(n-j)].
      Z sum = Z.ZERO;
      for (long j = 0; j <= n; ++j) {
        final long r = n - j;
        Z inner = Z.ZERO;
        for (long k = 0; k <= r; ++k) {
          inner = inner.multiply(j).add(Binomial.binomial(r, k).multiply(Functions.BELL.z(r + k)));
        }
        sum = sum.add(Binomial.binomial(n, j).multiply(inner));
      }
      return sum;
    });
  }
}
