package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A127631 Square of Riordan array (1, x*c(x)) where c(x) is the g.f. of A000108.
 * @author Gregory Morse
 */
public class A127631 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A127631() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(n)) ? new Q(Z.valueOf(1)) : new Q(k, n)
        .multiply(Integers.SINGLETON.sum(k, n, j -> Functions.BINOMIAL.z(Z.valueOf(2).multiply(j)
        .subtract(k).subtract(1), Z.valueOf(j).subtract(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(2)
        .multiply(n).subtract(j).subtract(1), Z.valueOf(n).subtract(j)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
