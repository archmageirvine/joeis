package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A324124 Triangle T(n,k), read by rows: coefficients for numerical integration near a singularity (n &gt;= 0 and 0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A324124 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    // The normalized weights have moments n^j/(2j+1). Convert to
    // binomial moments and invert to recover the weights at 0,...,n.
    final Q[] weights = new Q[n + 1];
    for (int k = 0; k <= n; ++k) {
      Q moment = Q.ZERO;
      for (int j = 0; j <= k; ++j) {
        moment = moment.add(new Q(Functions.STIRLING1.z(k, j).multiply(Z.valueOf(n).pow(j)), 2L * j + 1));
      }
      moment = moment.divide(Functions.FACTORIAL.z(k));
      weights[k] = Q.ZERO;
      for (int r = 0; r <= k; ++r) {
        final Q term = moment.multiply(Binomial.binomial(k, r));
        weights[r] = weights[r].add(((k - r) & 1) == 0 ? term : term.negate());
      }
    }
    Z scale = Z.ONE;
    for (final Q weight : weights) {
      scale = scale.lcm(weight.den());
    }
    final Z[] row = new Z[n + 1];
    for (int r = 0; r <= n; ++r) {
      row[n - r] = weights[r].multiply(scale).toZ();
    }
    return row;
  }
}
