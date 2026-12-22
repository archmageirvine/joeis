package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A239781 Number of pairs of functions f, g from a size n set into itself satisfying f(g(x)) = f(f(g(x))).
 * @author Gregory Morse
 */
public class A239781 extends LambdaSequence {

  /** Construct the sequence. */
  public A239781() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(0, n, k -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)))
        .multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        i -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(i)).multiply(Z.valueOf(k)
        .pow(i))).multiply(new Q(Z.valueOf(n).subtract(k).subtract(1)).pow(Z.valueOf(n).subtract(k)
        .subtract(i).longValueExact())).multiply(Z.valueOf(k).add(i).pow(n)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
