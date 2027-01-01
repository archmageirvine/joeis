package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A224247 G.f.: Sum_{n&gt;=1} x^n*(1+x)^d(n), where d(n) is the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A224247 extends LambdaSequence {

  /** Construct the sequence. */
  public A224247() {
    super(1, n -> {
      Z sum = Z.ZERO;
      // tau(k) <= 2 sqrt(k).
      for (long j = 0; j < n && j * j <= 4 * n; ++j) {
        sum = sum.add(Binomial.binomial(Functions.SIGMA0.l(n - j), j));
      }
      return sum;
    });
  }
}
