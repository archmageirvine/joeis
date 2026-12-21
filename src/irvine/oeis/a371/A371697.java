package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371697 Row sums of triangle A370262.
 * @author Gregory Morse
 */
public class A371697 extends LambdaSequence {

  /** Construct the sequence. */
  public A371697() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(0, n, k -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.valueOf(n)
        .subtract(k)), Z.valueOf(2).multiply(k).add(1)).multiply(Z.valueOf(2).multiply(n).add(1).pow(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
