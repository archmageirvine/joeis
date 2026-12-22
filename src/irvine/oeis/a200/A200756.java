package irvine.oeis.a200;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A200756 Triangle T(n,k) = coefficient of x^n in expansion of ((1 -sqrt(1 - 4*x - 4*x^2))/2)^k.
 * @author Gregory Morse
 */
public class A200756 extends LambdaTable {

  /** Construct the sequence. */
  public A200756() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = new Q(Z.valueOf(k)).multiply(Rationals.SINGLETON.sum(k, n,
        i -> new Q(Functions.BINOMIAL.z(Z.valueOf(i), Z.valueOf(n).subtract(i))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k).negate().add(Z.valueOf(2).multiply(i)).subtract(1),
        Z.valueOf(i).subtract(1))), i)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
