package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A101449 Triangle read by rows: T(n,k) is number of noncrossing trees with n edges and having k nonroot nodes of degree 1.
 * @author Gregory Morse
 */
public class A101449 extends LambdaTable {

  /** Construct the sequence. */
  public A101449() {
    super(1, 1, r -> new Integer[] {0, r - 1}, (n, k) -> {
      final Q value = (Z.valueOf(k).compareTo(Z.valueOf(n)) < 0) ? new Q(Z.ONE.shiftLeft(k)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k))))
        .multiply(Rationals.SINGLETON.sum(1, Z.valueOf(n).subtract(k).longValueExact(),
        i -> new Q(Z.NEG_ONE.pow(Z.valueOf(n).subtract(k).subtract(i))).multiply(new Q(Z.valueOf(2))
        .pow(Z.valueOf(n).subtract(k).subtract(i).longValueExact()))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(i)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(3).multiply(i), Z.valueOf(i).subtract(1)))))
        .divide(Z.valueOf(n).subtract(k)) : new Q(Z.valueOf(0));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
