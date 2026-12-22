package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A236903 Row sums of an analog of Pascal's triangle resulting from replacing addition with concatenation in the construction rule.
 * @author Gregory Morse
 */
public class A236903 extends LambdaSequence {

  /** Construct the sequence. */
  public A236903() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(0, n, k -> new Q(Z.valueOf(10).pow(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k))).subtract(1), 9));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
