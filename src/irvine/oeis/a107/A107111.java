package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A107111 Number array whose rows are the series reversions of x(1-x)/(1+x)^k, read by antidiagonals.
 * @author Gregory Morse
 */
public class A107111 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A107111() {
    super(0, 0, 0, 1, (n, k) -> {
      final Q value = new Q(Integers.SINGLETON.sum(0, k, j -> Functions.BINOMIAL.z(Z.valueOf(k).add(1).multiply(n),
        Z.valueOf(k).subtract(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(k).add(j), Z.valueOf(j)))),
        Z.valueOf(k).add(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
