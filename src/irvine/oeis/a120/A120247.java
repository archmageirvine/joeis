package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A120247 Triangle of Hankel transforms of binomial(n+k, k).
 * @author Gregory Morse
 */
public class A120247 extends LambdaTriangle {

  private static Z term(final int n, final int k) {
    Q v = (k + 1) / 2 % 2 == 0 ? Q.ONE : Q.NEG_ONE;
    for (int j = 0; j < k; ++j) {
      v = v.multiply(new Q(Functions.BINOMIAL.z(n + j + 1L, k + 1L), Functions.BINOMIAL.z(k + j + 1L, k + 1L)));
    }
    return v.toZ();
  }

  /** Construct the sequence. */
  public A120247() {
    super(0, A120247::term);
  }
}
