package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A378062 Array read by ascending antidiagonals: A(n, k) = (n + 1)*binomial(2*k + n - 1, k - 1)^2 / (2*k + n - 1) for k &gt; 0, and A(n, 0) = 0.
 * @author Gregory Morse
 */
public class A378062 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A378062() {
    super(0, 0, 0, 1, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(0)) ? new Q(Z.valueOf(0)) : new Q(Z.valueOf(n).add(1)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(k).add(n).subtract(1), Z.valueOf(k)
        .subtract(1)).pow(2)), Z.valueOf(2).multiply(k).add(n).subtract(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
