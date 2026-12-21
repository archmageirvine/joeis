package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242432 Length of longest chain of nonempty proper subsemigroups of the monoid of partial injective orientation-preserving functions of a chain with n elements.
 * @author Gregory Morse
 */
public class A242432 extends LambdaSequence {

  /** Construct the sequence. */
  public A242432() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(-2).subtract(n)).add(Rationals.SINGLETON.sum(0, n,
        i -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(i))).multiply(new Q((Z.valueOf(i)
        .compareTo(Z.valueOf(1)) < 0) ? Z.valueOf(0) : Functions.BIG_OMEGA.z(Z.valueOf(i)))
        .add(new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(i)).subtract(1).multiply(i), 2))
        .add(2))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
