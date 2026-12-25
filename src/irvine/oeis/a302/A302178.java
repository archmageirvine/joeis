package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A302178 The number of 3D walks of semilength n in a quadrant returning to the origin.
 * @author Gregory Morse
 */
public class A302178 extends LambdaSequence {

  /** Construct the sequence. */
  public A302178() {
    super(0, n -> {
      Z sum = Z.ZERO;
      for (long i = 0; i <= n; ++i) {
        final Z left = Functions.CATALAN.z(i).multiply(Binomial.binomial(2 * n, 2 * i));
        for (long j = 0; j <= n - i; ++j) {
          final long k = n - i - j;
          sum = sum.add(left.multiply(Functions.CATALAN.z(j)).multiply(Binomial.binomial(2 * (n - i), 2 * j)).multiply(Binomial.binomial(2 * k, k)));
        }
      }
      return sum;
    });
  }
}
