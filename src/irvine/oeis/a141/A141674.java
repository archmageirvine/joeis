package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A141674 Triangle T(n,m) read by rows: T(n,m) = sigma_0(n) * A126988(n,m).
 * @author Gregory Morse
 */
public class A141674 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A141674() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Functions.SIGMA.z(0, Z.valueOf(n)))
        .multiply(Z.valueOf(k).equals(Z.valueOf(1)) ? new Q(Z.valueOf(n)) : (Z.valueOf(n)
        .mod(Z.valueOf(k)).equals(Z.valueOf(0)) ? new Q(n, k) : new Q(Z.valueOf(0))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
