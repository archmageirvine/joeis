package irvine.oeis.a198;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A198258 Row sums of A197655.
 * @author Gregory Morse
 */
public class A198258 extends LambdaSequence {

  /** Construct the sequence. */
  public A198258() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(0, n, k -> (Z.valueOf(n).equals(Z.valueOf(2).multiply(k)
        .add(1)) ? new Q(Z.valueOf(6)) : new Q(Z.valueOf(1).add(k)).multiply(new Q(Z.valueOf(1))
        .subtract(new Q(Z.valueOf(n).subtract(k), Z.valueOf(1).add(k)).pow(6))).divide(Z.valueOf(2)
        .multiply(k).add(1).subtract(n))).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))
        .pow(6)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
