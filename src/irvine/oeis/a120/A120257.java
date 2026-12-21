package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A120257 Triangle of Hankel transforms of certain binomial sums.
 * @author Gregory Morse
 */
public class A120257 extends LambdaTriangle {

  private static Z term(final int n, final int k) {
    Q v = (k + 1) / 2 % 2 == 0 ? Q.ONE : Q.NEG_ONE;
    for (int j = 0; j < n - k; ++j) {
      v = v.multiply(new Q(Functions.BINOMIAL.z(2L * k + 2 + j, k + 1L), Functions.BINOMIAL.z(k + 1L + j, j)));
    }
    return v.toZ();
  }

  /** Construct the sequence. */
  public A120257() {
    super(0, A120257::term);
  }
}
