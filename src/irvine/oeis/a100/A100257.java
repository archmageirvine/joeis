package irvine.oeis.a100;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A100257 Triangle of expansions of 2^(k-1)*x^k in terms of T(n,x), in descending degrees n of T, with T the Chebyshev polynomials.
 * @author Gregory Morse
 */
public class A100257 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A100257() {
    super(0, 1, 1, (n, k) -> {
      final Q value = Z.valueOf(n).equals(Z.valueOf(1)) ? new Q(Z.valueOf(1)) : ((Z.valueOf(k).isEven() || (Z.valueOf(n)
        .compareTo(Z.valueOf(0)) < 0) || (Z.valueOf(k)
        .compareTo(Z.valueOf(n)) > 0)) ? new Q(Z.valueOf(0)) : ((Z.valueOf(k).compareTo(Z.valueOf(n)
        .subtract(1)) >= 0) ? new Q(Functions.BINOMIAL.z(new Q(n, 2).floor().multiply(2), new Q(n,
        2).floor()), 2) : new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), new Q(k, 2).floor()))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
