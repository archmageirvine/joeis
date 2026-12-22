package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A091320 Triangle read by rows: T(n,k) is the number of noncrossing trees with n edges and k leaves.
 * @author Gregory Morse
 */
public class A091320 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A091320() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(1, n).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)))
        .multiply(Rationals.SINGLETON.sum(0, n, j -> new Q(Z.valueOf(2)).pow(Z.valueOf(n).add(1)
        .subtract(Z.valueOf(2).multiply(k)).add(j).longValueExact())
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(k).subtract(1).subtract(j)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
