package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A143087 Triangle read by rows: T(n,k) = (2*2^min(k,n-k) - 1)*binomial(n,k).
 * @author Gregory Morse
 */
public class A143087 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A143087() {
    super(0, 0, 0, (n, k) -> {
      final Q value = ((Z.valueOf(k).compareTo(new Q(n, 2).floor()) <= 0) ? new Q(Z.valueOf(2).pow(Z.valueOf(k).add(1))
        .subtract(1)) : new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k).add(1).longValueExact())
        .subtract(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
