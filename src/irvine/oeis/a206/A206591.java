package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206591 E.g.f.: Sum_{n&gt;=0} x^(n^2)*exp(n^2*x).
 * @author Gregory Morse
 */
public class A206591 extends LambdaSequence {

  /** Construct the sequence. */
  public A206591() {
    super(0, n -> {
      Z sum = Z.ZERO;
      final long limit = Functions.SQRT.l(n);
      for (long k = 0; k <= limit; ++k) {
        final long j = k * k;
        sum = sum.add(Functions.FALLING_FACTORIAL.z(n, j).multiply(Z.valueOf(k).square().pow(n - j)));
      }
      return sum;
    });
  }
}
