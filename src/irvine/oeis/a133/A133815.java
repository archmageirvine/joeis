package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A133815 Square array of Hankel transforms of binomial(n+k,floor((n+k)/2)), read by antidiagonals.
 * @author Gregory Morse
 */
public class A133815 extends LambdaTriangle {

  private static Z term(final int n, final int k) {
    final int r = (k + 1) / 2;
    Q v = n / 2 * (k & 1) % 2 == 0 ? Q.ONE : Q.NEG_ONE;
    for (int j = 0; j < r - (k & 1); ++j) {
      v = v.multiply(new Q(Functions.BINOMIAL.z(n + (long) r + j, r), Functions.BINOMIAL.z(r + (long) j, r)));
    }
    return v.toZ();
  }

  /** Construct the sequence. */
  public A133815() {
    super(0, (n, k) -> term(n - k, k));
  }
}
