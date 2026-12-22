package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A239750 Number of ordered pairs of endofunctions (f,g) on a set of n elements satisfying g(f(x)) = f(f(f(x))).
 * @author Gregory Morse
 */
public class A239750 extends LambdaSequence {

  /** Construct the sequence. */
  public A239750() {
    super(0, n -> {
      final Q value = (Z.valueOf(n).compareTo(Z.valueOf(2)) < 0) ? new Q(Z.valueOf(1)) : Rationals.SINGLETON.sum(0, n,
        k -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.valueOf(k).pow(n)))
        .multiply(new Q(Z.valueOf(n).subtract(1)).pow(Z.valueOf(n).subtract(k).longValueExact())));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
