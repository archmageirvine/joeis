package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A110488 A number triangle based on the Catalan numbers.
 * @author Gregory Morse
 */
public class A110488 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A110488() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(), j -> new Q(Z.valueOf(j)
        .add(1).multiply(2).multiply(Z.valueOf(k).subtract(1).pow(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).multiply(2).add(1), Z.valueOf(n)
        .subtract(k).subtract(j))), Z.valueOf(n).subtract(k).add(j).add(2)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
