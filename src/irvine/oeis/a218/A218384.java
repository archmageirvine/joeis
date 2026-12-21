package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A218384 Number of nonempty subsets S of the powerset of a set of size n that have the even intersection property.
 * @author Gregory Morse
 */
public class A218384 extends LambdaSequence {

  /** Construct the sequence. */
  public A218384() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(1)).add(new Q(Z.valueOf(2)).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n)
        .subtract(1).longValueExact(), i -> new Q(Z.valueOf(-1).pow(Z.valueOf(n).subtract(i).subtract(1))
        .multiply(Z.valueOf(2).pow(Z.ONE.shiftLeft(i).subtract(1)).subtract(1)))
        .multiply(Rationals.SINGLETON.product(1, i, j -> new Q(Z.valueOf(2).pow(Z.valueOf(n).subtract(j)
        .add(1)).subtract(1), Z.ONE.shiftLeft(j).subtract(1)))).multiply(Z.valueOf(2)
        .pow(Functions.BINOMIAL.z(Z.valueOf(n).subtract(i), Z.valueOf(2)))))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
