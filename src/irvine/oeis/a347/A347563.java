package irvine.oeis.a347;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A347563 Binomial complement triangle, T(n,k) = LCM(1,...,n)/binomial(n,k) for 0 &lt;= k &lt;= n, a(0) = T(0,0) = 0, read by rows.
 * @author Gregory Morse
 */
public class A347563 extends LambdaTriangle {

  /** Construct the sequence. */
  public A347563() {
    super(0, (n, k) -> {
      Z lcm = Z.ZERO;
      if (n > 0) {
        lcm = Z.ONE;
        for (int j = 2; j <= n; ++j) {
          lcm = lcm.lcm(Z.valueOf(j));
        }
      }
      return lcm.divide(Binomial.binomial(n, k));
    });
  }
}
