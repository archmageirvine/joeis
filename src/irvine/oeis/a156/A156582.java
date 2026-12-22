package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A156582 Square array T(n, k) = (k+2)^binomial(n, 2) with T(n, 0) = n!, read by antidiagonals.
 * @author Gregory Morse
 */
public class A156582 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A156582() {
    super(0, 0, 0, -1, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(0)) ? new Q(Functions.FACTORIAL.z(n)) : new Q(Z.valueOf(k).add(2))
        .pow(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(2)).longValueExact());
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
