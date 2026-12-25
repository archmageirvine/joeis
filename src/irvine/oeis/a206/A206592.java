package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206592 E.g.f.: Sum_{n&gt;=0} x^(n^2) * exp(n*x).
 * @author Gregory Morse
 */
public class A206592 extends LambdaSequence {

  /** Construct the sequence. */
  public A206592() {
    super(0, n -> {
      Z sum = Z.ZERO;
      final long limit = Functions.SQRT.l(n);
      for (long k = 0; k <= limit; ++k) {
        final long j = k * k;
        sum = sum.add(Functions.FALLING_FACTORIAL.z(n, j).multiply(Z.valueOf(k).pow(n - j)));
      }
      return sum;
    });
  }
}
