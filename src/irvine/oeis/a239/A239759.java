package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A239759 Number of pairs of functions (f,g) from a set of n elements into itself satisfying f(g(x)) = g(f(g(x))).
 * @author Gregory Morse
 */
public class A239759 extends LambdaSequence {

  /** Construct the sequence. */
  public A239759() {
    super(0, n -> {
      final Q value = Z.valueOf(n).equals(Z.valueOf(0)) ? new Q(Z.valueOf(1)) : Rationals.SINGLETON.sum(1, n,
        k -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.valueOf(k).pow(k)))
        .multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        j -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(j)).multiply(Z.valueOf(k)
        .pow(j)).multiply(Z.valueOf(j).add(k).subtract(1).pow(j))).multiply(new Q(Z.valueOf(n)
        .subtract(k).multiply(Z.valueOf(j).add(k))).pow(Z.valueOf(n).subtract(j)
        .subtract(k).longValueExact())))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
