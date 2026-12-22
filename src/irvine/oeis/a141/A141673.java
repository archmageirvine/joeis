package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A141673 Triangle T(n,m) read by rows: T(n,1) = n; T(n,m) = A008683(n)*n/m if m is a divisor of n, where m = 2..n, otherwise T(n,m) = 0.
 * @author Gregory Morse
 */
public class A141673 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A141673() {
    super(1, 1, 1, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(1)) ? new Q(Z.valueOf(n)) : (Z.valueOf(n)
        .mod(Z.valueOf(k)).equals(Z.valueOf(0)) ? new Q(Functions.MOBIUS.z(n).multiply(n),
        k) : new Q(Z.valueOf(0)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
