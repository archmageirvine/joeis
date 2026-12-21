package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A101409 Triangle read by rows: T(n,k) is the number of noncrossing trees with n edges in which the leftmost leaf is at level k.
 * @author Gregory Morse
 */
public class A101409 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A101409() {
    super(1, 1, 1, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, Z.valueOf(k).subtract(1).longValueExact(), i -> new Q(Z.valueOf(k)
        .add(i), Z.valueOf(2).multiply(n).subtract(k).add(i)).multiply(Functions.BINOMIAL.z(Z.valueOf(k)
        .subtract(1), Z.valueOf(i))).multiply(Functions.BINOMIAL.z(Z.valueOf(3).multiply(n)
        .subtract(Z.valueOf(2).multiply(k)).add(i).subtract(1), Z.valueOf(n).subtract(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
