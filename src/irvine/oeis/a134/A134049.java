package irvine.oeis.a134;

import java.util.Arrays;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A134049 Triangle T, read by rows, where T(n,k) = [T^(2^k)](n-k,0) * (2^k)^(n-k) for n&gt;=k&gt;=0 such that row n of the 2^(n-1)-th root of T consists solely of integers given by: [T^( 1/2^(n-1) )](n,k) = (2^k)^(n-k) for n&gt;=0.
 * @author Gregory Morse
 */
public class A134049 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    if (n == 0) {
      return new Z[] {Z.ONE};
    }
    // In a power p, the lower row u is multiplied by
    // F(N)=((I+N)^p-I)/N, where N is the preceding strict triangle.
    // Invert F as a series, truncated by nilpotency, to recover u.
    final Q p = new Q(Z.ONE, Z.ONE.shiftLeft(n - 1));
    final Q[] f = new Q[n];
    final Q[] inverse = new Q[n];
    f[0] = p;
    inverse[0] = p.reciprocal();
    for (int j = 1; j < n; ++j) {
      f[j] = f[j - 1].multiply(p.subtract(new Q(j))).divide(new Q(j + 1));
      Q sum = Q.ZERO;
      for (int k = 1; k <= j; ++k) {
        sum = sum.add(f[k].multiply(inverse[j - k]));
      }
      inverse[j] = sum.negate().divide(p);
    }
    Z[] values = new Z[n];
    final Q[] result = new Q[n];
    Arrays.fill(result, Q.ZERO);
    for (int k = 0; k < n; ++k) {
      values[k] = Z.ONE.shiftLeft(Math.multiplyExact(k, n - k));
    }
    for (int j = 0; j < n; ++j) {
      for (int k = 0; k < n - j; ++k) {
        result[k] = result[k].add(inverse[j].multiply(new Q(values[k])));
      }
      final Z[] next = new Z[n - j - 1];
      for (int k = 0; k < next.length; ++k) {
        Z sum = Z.ZERO;
        for (int i = k + 1; i < values.length; ++i) {
          sum = sum.add(values[i].multiply(get(i, k)));
        }
        next[k] = sum;
      }
      values = next;
    }
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = 0; k < n; ++k) {
      if (!result[k].isInteger()) {
        throw new ArithmeticException("Nonintegral triangle entry");
      }
      row[k] = result[k].num();
    }
    return row;
  }
}
