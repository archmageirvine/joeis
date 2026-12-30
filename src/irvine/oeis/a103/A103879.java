package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A103879 Square array T(n,k) read by antidiagonals: numerators of Stirling numbers of first kind with negative argument S1(-n,k), n,k&gt;=0.
 * @author Gregory Morse
 */
public class A103879 extends BoundedLambdaArray {

  static Q stirling(final int n, final int k) {
    if (n == 0) {
      return k == 0 ? Q.ONE : Q.ZERO;
    }
    Q sum = Q.ZERO;
    for (int j = 1; j <= n; ++j) {
      final Z b = Binomial.binomial(n, j);
      sum = sum.add(new Q(((j + k) & 1) == 1 ? b : b.negate(), Z.valueOf(j).pow(k)));
    }
    return sum.divide(Functions.FACTORIAL.z(n));
  }

  /** Construct the sequence. */
  public A103879() {
    super(0, 0, 0, 1, (n, k) -> stirling(n, k).num());
  }
}
