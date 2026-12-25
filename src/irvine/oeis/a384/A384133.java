package irvine.oeis.a384;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A384133 Triangle read by rows: T(n,k) is the number of linear intervals of height k in the Tamari lattice Tam_n (0 &lt;= k &lt; n).
 * @author Gregory Morse
 */
public class A384133 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A384133() {
    super(1, 1, 0, (n, k) -> {
      if (k == 0) {
        return Functions.CATALAN.z(n);
      }
      return k == 1 ? Binomial.binomial(2L * n - 1, n - 2)
        : Binomial.binomial(2L * n - k, n - k - 1).multiply2();
    });
  }
}
