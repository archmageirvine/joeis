package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A398478 a(n) = Sum_{j=0..n} binomial(n + j, j) * n^(n - j) / (j + 1). Row sums of A398477.
 * @author Gregory Morse
 */
public class A398478 extends LambdaSequence {

  /** Construct the sequence. */
  public A398478() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(0, n, j -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(j), Z.valueOf(j))
        .multiply(Z.valueOf(n).pow(Z.valueOf(n).subtract(j))), Z.valueOf(j).add(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
