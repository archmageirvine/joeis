package irvine.oeis.a213;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;

/**
 * A213450 Numerators of higher order Bernoulli numbers.
 * @author Gregory Morse
 */
public class A213450 extends LambdaSequence {

  /** Construct the sequence. */
  public A213450() {
    super(0, n -> {
      final long m = 2 * n + 2;
      Q sum = Q.ZERO;
      for (long k = 1; k <= m; ++k) {
        sum = sum.add(new Q(Functions.STIRLING1.z(m, k), k + 1));
      }
      return sum.multiply(m - 1).num().abs();
    });
  }
}
