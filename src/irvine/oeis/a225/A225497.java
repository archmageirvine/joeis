package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225497 Total number of rooted labeled trees over all forests on {1,2,...,n} in which one tree has been specially designated.
 * @author Gregory Morse
 */
public class A225497 extends LambdaSequence {

  /** Construct the sequence. */
  public A225497() {
    super(1, n -> {
      final Q value = Rationals.SINGLETON.sum(1, n, k -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1),
        Z.valueOf(k).subtract(1))).multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(n)
        .subtract(k).longValueExact())).multiply(Z.valueOf(k).square()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
