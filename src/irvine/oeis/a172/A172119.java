package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A172119 Sum the k preceding elements in the same column and add 1 every time.
 * @author Gregory Morse
 */
public class A172119 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A172119() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, new Q(Z.valueOf(n).subtract(k), Z.valueOf(k)
        .add(1)).floor().longValueExact(), j -> new Q(Z.NEG_ONE.pow(j)).multiply(new Q(Z.valueOf(2))
        .pow(Z.valueOf(n).subtract(k).subtract(Z.valueOf(k).add(1).multiply(j)).longValueExact()))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).subtract(Z.valueOf(k).multiply(j)),
        Z.valueOf(n).subtract(k).subtract(Z.valueOf(k).add(1).multiply(j)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
