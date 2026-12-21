package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A190526 Number of words of length n on alphabet {1,2,...,n} with no adjacent 1's.
 * @author Gregory Morse
 */
public class A190526 extends LambdaSequence {

  /** Construct the sequence. */
  public A190526() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(0, new Q(n, 2).ceiling().longValueExact(),
        i -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(i).add(1), Z.valueOf(i)))
        .multiply(new Q(Z.valueOf(n).subtract(1)).pow(Z.valueOf(n).subtract(i).longValueExact())));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
