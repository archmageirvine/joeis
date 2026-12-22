package irvine.oeis.a210;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A210658 Triangle of partial sums of Catalan numbers.
 * @author Gregory Morse
 */
public class A210658 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A210658() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(k, n, i -> new Q(Functions.BINOMIAL.z(Z.valueOf(2).multiply(i),
        Z.valueOf(i)), Z.valueOf(i).add(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
