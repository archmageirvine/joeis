package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A125175 Triangle T(n,k) = |A053123(n/2+k/2,k)| for even n+k, T(n,k)= A082985((n+k-1)/2,k) for odd n+k; read by rows, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A125175 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A125175() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(n).add(k).isEven() ? new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(1),
        Z.valueOf(k))) : new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k))
        .multiply(Z.valueOf(n).add(k)), Z.valueOf(n).subtract(k));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
